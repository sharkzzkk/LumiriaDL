# Guia de desenvolvimento

## Ambiente

Use JDK 21, Android SDK Platform 35 e Build Tools 35.0.0. O wrapper Gradle está versionado, portanto não é necessário instalar Gradle globalmente.

```bash
java -version
./gradlew --version
```

No Linux/macOS, torne o wrapper executável se necessário:

```bash
chmod +x gradlew
```

## Comandos úteis

```bash
# Compilar debug arm64
./gradlew assembleGenericDebug -PnoSplits

# Compilar release arm64
./gradlew assembleGenericRelease -PnoSplits

# Rodar testes unitários
./gradlew test

# Verificar lint da release
./gradlew lintGenericRelease

# Limpar outputs
./gradlew clean
```

O parâmetro `-PnoSplits` usa o ABI definido em `ABI_FILTERS` no `gradle.properties`. A configuração atual produz `arm64-v8a`. Sem esse parâmetro, o Gradle pode gerar splits/universal APK conforme a configuração do módulo.

## Variantes

| Flavor | Build | Uso |
|---|---|---|
| `generic` | `GenericDebug` / `GenericRelease` | APK público deste repositório |
| `githubPreview` | `GithubPreviewDebug` / `GithubPreviewRelease` | Testes com application ID `.preview` |
| `fdroid` | `FdroidDebug` / `FdroidRelease` | Distribuição F-Droid |

## Organização do código

- `app/src/main/java/com/junkfood/seal/ui`: telas e componentes Compose.
- `app/src/main/java/com/junkfood/seal/util`: rede, downloads, preferências, arquivos, notificações e atualização.
- `app/src/main/java/com/junkfood/seal/database`: Room, histórico e backup.
- `color/`: implementação de paletas e cores dinâmicas.
- `buildSrc/`: versão atual e convenções auxiliares do Gradle.

## Alterando a versão

A versão é definida em `buildSrc/src/main/kotlin/Version.kt`. O formato atual é `2.0.0-alpha.5`. Ao alterar a versão:

1. Atualize `currentVersion`.
2. Confirme que o `versionCode` derivado continua compatível com o `defaultConfig`.
3. Compile a variante release.
4. Crie uma tag correspondente, por exemplo `v2.0.0-alpha.6`.

## Pull requests

Uma PR deve conter:

- descrição do problema e da solução;
- passos de teste reproduzíveis;
- impacto em permissões, armazenamento, rede ou notificações;
- screenshots para mudanças de interface;
- observação sobre migrações de banco, quando aplicável.

Não envie keystores, `keystore.properties`, cookies, tokens, dumps de banco ou URLs privadas.

## Relatórios de erro

Inclua versão do app, Android/API, arquitetura, site/serviço envolvido e a mensagem de erro. Remova cookies, tokens, cabeçalhos de autenticação, URLs privadas e dados pessoais antes de publicar logs.
