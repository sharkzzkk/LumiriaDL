# Processo de release

## Visão geral

A branch `main` contém o código. Uma Release pública só é criada quando uma tag semântica `v*` é enviada ao GitHub. O workflow `.github/workflows/android-release.yml` compila, assina, calcula checksum e cria a Release com os arquivos anexados.

## Pré-requisitos

Os secrets abaixo precisam existir em **Settings → Secrets and variables → Actions**:

- `ANDROID_KEYSTORE_BASE64`
- `ANDROID_KEYSTORE_PASSWORD`
- `ANDROID_KEY_ALIAS`
- `ANDROID_KEY_PASSWORD`

O script `setup-signing.sh` configura esses secrets usando a CLI `gh`. A mesma keystore deve ser preservada para que atualizações sejam instaláveis sobre a versão anterior.

## Publicar uma versão

1. Atualize `currentVersion` em `buildSrc/src/main/kotlin/Version.kt`.
2. Atualize changelog/documentação se necessário.
3. Compile e teste localmente:

   ```bash
   ./gradlew test
   ./gradlew assembleGenericRelease -PnoSplits
   ```

4. Faça commit e push da alteração:

   ```bash
   git add .
   git commit -m "Prepare Lumiria 2.0.0-alpha.6"
   git push origin main
   ```

5. Crie e envie a tag anotada:

   ```bash
   git tag -a v2.0.0-alpha.6 -m "Lumiria 2.0.0-alpha.6"
   git push origin v2.0.0-alpha.6
   ```

6. Acompanhe a execução em [Actions](https://github.com/sharkzzkk/LumiriaDL/actions).

## O que a pipeline publica

Para uma tag `v2.0.0-alpha.6`, o workflow publica:

- `Lumiria-2.0.0-alpha.6-arm64-v8a.apk` — APK assinado;
- `SHA256SUMS.txt` — checksum SHA-256 do APK;
- notas da versão com versão, arquitetura, SDK, instalação e avisos.

Tags com `alpha`, `beta` ou `rc` viram Releases marcadas como **pre-release**. Tags estáveis, como `v2.0.0`, viram Releases normais e são marcadas como latest.

## Verificação pós-release

```bash
gh release view v2.0.0-alpha.6 --repo sharkzzkk/LumiriaDL
gh release download v2.0.0-alpha.6 --repo sharkzzkk/LumiriaDL
sha256sum -c SHA256SUMS.txt
```

Também valide a assinatura localmente com `apksigner` quando o Android SDK estiver disponível:

```bash
apksigner verify --verbose Lumiria-2.0.0-alpha.6-arm64-v8a.apk
```

## Falhas comuns

- **Secrets ausentes:** a etapa de restauração da keystore falha antes da compilação.
- **Keystore diferente:** o APK não atualiza uma instalação existente assinada por outra chave.
- **Tag fora do formato:** apenas tags iniciadas por `v` disparam a pipeline de release.
- **Versão divergente:** mantenha a tag e `currentVersion` sincronizados.
- **Build cancelada:** corrija a branch, remova a tag somente se necessário e publique uma nova tag de correção.
