#!/data/data/com.termux/files/usr/bin/bash
set -Eeuo pipefail

# Configure Android release signing for local builds and GitHub Actions.
# This script is safe to commit: passwords and keystores stay outside Git.

REPO_DEFAULT="sharkzzkk/LumiriaDL"
REPO="${GH_REPO:-}"
KEY_ALIAS="${ANDROID_KEY_ALIAS:-lumiria}"
CONFIG_DIR="${XDG_CONFIG_HOME:-$HOME/.config}/lumiria"
KEYSTORE="${ANDROID_KEYSTORE_FILE:-$CONFIG_DIR/lumiria-release.jks}"
LOCAL_PROPERTIES="${LUMIRIA_KEYSTORE_PROPERTIES:-keystore.properties}"

fail() {
  printf 'Erro: %s\n' "$*" >&2
  exit 1
}

command -v gh >/dev/null 2>&1 || fail "gh não encontrado. No Termux, instale com: pkg install gh"
command -v keytool >/dev/null 2>&1 || fail "keytool não encontrado. Instale um JDK no Termux, por exemplo: pkg install openjdk-21"
command -v base64 >/dev/null 2>&1 || fail "base64 não encontrado. Instale coreutils: pkg install coreutils"

if ! gh auth status >/dev/null 2>&1; then
  fail "Execute primeiro: gh auth login"
fi

if [[ -z "$REPO" ]] && git rev-parse --is-inside-work-tree >/dev/null 2>&1; then
  remote="$(git remote get-url origin 2>/dev/null || true)"
  if [[ "$remote" =~ github\.com[:/]([^/]+/[^/.]+)(\.git)?$ ]]; then
    REPO="${BASH_REMATCH[1]}"
  fi
fi
REPO="${REPO:-$REPO_DEFAULT}"

printf 'Repositório: %s\n' "$REPO"
printf 'Keystore: %s\n' "$KEYSTORE"
printf 'Alias: %s\n' "$KEY_ALIAS"

mkdir -p "$(dirname "$KEYSTORE")"
umask 077

if [[ -f "$KEYSTORE" ]]; then
  printf 'Keystore existente encontrada; ela será reutilizada.\n'
  read -r -s -p 'Senha da keystore: ' STORE_PASSWORD
  printf '\n'
  read -r -s -p 'Senha da chave (Enter para usar a mesma): ' KEY_PASSWORD
  printf '\n'
  KEY_PASSWORD="${KEY_PASSWORD:-$STORE_PASSWORD}"
else
  read -r -s -p 'Nova senha da keystore: ' STORE_PASSWORD
  printf '\n'
  read -r -s -p 'Confirme a senha da keystore: ' STORE_PASSWORD_CONFIRM
  printf '\n'
  [[ "$STORE_PASSWORD" == "$STORE_PASSWORD_CONFIRM" ]] || fail "As senhas da keystore não conferem."
  read -r -s -p 'Senha da chave (Enter para usar a mesma): ' KEY_PASSWORD
  printf '\n'
  KEY_PASSWORD="${KEY_PASSWORD:-$STORE_PASSWORD}"

  keytool -genkeypair -v \
    -keystore "$KEYSTORE" \
    -storepass "$STORE_PASSWORD" \
    -keypass "$KEY_PASSWORD" \
    -alias "$KEY_ALIAS" \
    -keyalg RSA \
    -keysize 2048 \
    -validity 10000 \
    -dname 'CN=Lumiria Release, OU=Android, O=Lumiria, C=BR'
fi

# Create/update the ignored local Gradle properties file.
cat > "$LOCAL_PROPERTIES" <<EOF
storeFile=$KEYSTORE
storePassword=$STORE_PASSWORD
keyAlias=$KEY_ALIAS
keyPassword=$KEY_PASSWORD
EOF
chmod 600 "$LOCAL_PROPERTIES"

# Termux's base64 does not consistently support GNU's -w option.
KEYSTORE_BASE64="$(base64 < "$KEYSTORE" | tr -d '\n')"

printf '%s' "$KEYSTORE_BASE64" | gh secret set ANDROID_KEYSTORE_BASE64 --repo "$REPO"
printf '%s' "$STORE_PASSWORD" | gh secret set ANDROID_KEYSTORE_PASSWORD --repo "$REPO"
printf '%s' "$KEY_ALIAS" | gh secret set ANDROID_KEY_ALIAS --repo "$REPO"
printf '%s' "$KEY_PASSWORD" | gh secret set ANDROID_KEY_PASSWORD --repo "$REPO"

printf '\nConcluído.\n'
printf 'Secrets configurados em %s.\n' "$REPO"
printf 'Configuração local criada em %s.\n' "$LOCAL_PROPERTIES"
printf 'Não apague a keystore: %s\n' "$KEYSTORE"
printf 'Para disparar o workflow: gh workflow run android-release.yml --repo %s\n' "$REPO"
