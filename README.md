# Lumiria

> **Lumiria Media Downloader** — aplicativo Android para baixar vídeos, fotos, GIFs, áudios, thumbnails e playlists usando `yt-dlp` (com suporte aprimorado a Pinterest).

[![Android Release](https://github.com/sharkzzkk/LumiriaDL/actions/workflows/android-release.yml/badge.svg)](https://github.com/sharkzzkk/LumiriaDL/actions/workflows/android-release.yml)
[![Última release](https://img.shields.io/github/v/release/sharkzzkk/LumiriaDL?include_prereleases&label=release)](https://github.com/sharkzzkk/LumiriaDL/releases)
[![Licença GPL-3.0](https://img.shields.io/badge/licença-GPL--3.0-blue.svg)](LICENSE)

## O que é

Lumiria é um downloader de mídia para Android com interface nativa em Jetpack Compose. O app recebe links compartilhados ou colados, consulta as informações da mídia e permite escolher formato, qualidade, áudio, legendas e diretório de destino antes do download.

O projeto é derivado da base do Seal e mantém a integração com `yt-dlp` e seus créditos de software livre. O nome, identidade visual e configuração de distribuição deste repositório são Lumiria.

## Recursos

- Download de vídeos, fotos, GIFs e áudio a partir de URLs compatíveis com `yt-dlp` (incluindo Pinterest, YouTube, Instagram, TikTok e centenas de outros sites).
- Pins do Pinterest que retornam uma imagem sem formatos de vídeo são baixados como mídia principal, preservando o nome, diretório e histórico do download.
- Compartilhamento direto de links para o Lumiria pelo menu do Android.
- Download de playlists com seleção de intervalo.
- Escolha de qualidade e formato de vídeo.
- Extração e conversão de áudio.
- Download de thumbnail e incorporação de legendas quando disponíveis.
- Histórico de downloads com abertura, remoção e exclusão de arquivos.
- Fila de downloads, notificações de progresso e execução em segundo plano.
- Atualização do `yt-dlp` pelo próprio aplicativo.
- Suporte a cookies no formato Netscape para sites que exigem autenticação.
- Limite de velocidade, downloads concorrentes e downloader externo `aria2`.
- Templates de comandos personalizados para usuários avançados.
- SponsorBlock, modo privado, tema escuro, cores dinâmicas e múltiplos idiomas.

> **Responsabilidade de uso:** baixe somente conteúdo que você tem autorização para baixar. Respeite os termos dos sites, direitos autorais e legislação aplicável.

## Baixar e instalar

Acesse a página de [Releases](https://github.com/sharkzzkk/LumiriaDL/releases) e baixe o APK correspondente à versão desejada. O build publicado pelo workflow é otimizado para aparelhos **arm64-v8a** e vem assinado pela keystore de release do projeto.

No Android:

1. Baixe o arquivo `.apk` da release.
2. Abra o arquivo pelo gerenciador de arquivos ou pela notificação de download.
3. Autorize a instalação da fonte usada, se o Android solicitar.
4. Confirme a instalação.

O checksum `SHA256SUMS.txt` publicado junto com cada release pode ser usado para verificar a integridade do download.

## Requisitos

| Item | Valor |
|---|---|
| Android mínimo | API 24 / Android 7.0 |
| Android alvo | API 35 |
| Arquitetura da release atual | arm64-v8a |
| Java para desenvolvimento | JDK 21 |
| Gradle | Wrapper incluído no projeto |
| Android SDK | Platform 35 e Build Tools 35.0.0 |

## Compilar localmente

Clone o repositório e use o Gradle Wrapper:

```bash
git clone https://github.com/sharkzzkk/LumiriaDL.git
cd LumiriaDL
./gradlew assembleGenericRelease -PnoSplits
```

O APK será criado em `app/build/outputs/apk/generic/release/`.

Para uma build de desenvolvimento:

```bash
./gradlew assembleGenericDebug -PnoSplits
```

O projeto possui três flavors de distribuição:

- `generic`: flavor padrão, usado nas releases deste repositório.
- `githubPreview`: application ID com sufixo `.preview`.
- `fdroid`: flavor com identificação específica para F-Droid.

## Assinatura

A assinatura não fica no Git. Para configurar uma máquina local ou o Termux automaticamente:

```bash
bash setup-signing.sh
```

O script gera/reutiliza a keystore em `~/.config/lumiria/`, cria o `keystore.properties` ignorado pelo Git e configura os secrets do GitHub usando `gh`.

Leia [SIGNING.md](SIGNING.md) para o modelo manual e os nomes exatos dos secrets.

## Releases oficiais

A publicação oficial é feita por tag:

```bash
git tag -a v1.0.0 -m "Lumiria 1.0.0"
git push origin v1.0.0
```

O workflow então:

1. Prepara JDK 21 e Android SDK.
2. Restaura a keystore exclusivamente no runner.
3. Compila o APK `genericRelease`.
4. Renomeia o APK com versão e arquitetura.
5. Gera `SHA256SUMS.txt`.
6. Cria uma GitHub Release pública com notas, APK e checksum.

Veja o procedimento detalhado em [docs/RELEASE_PROCESS.md](docs/RELEASE_PROCESS.md).

## Estrutura do projeto

```text
app/                         Aplicativo Android principal
color/                       Biblioteca de cores/Material
buildSrc/                    Lógica de versão e convenções Gradle
gradle/                     Version catalog e Gradle Wrapper
.github/workflows/           CI e publicação das releases
docs/                        Documentação operacional
SIGNING.md                   Configuração de assinatura
setup-signing.sh             Configuração automática no Termux
```

## Desenvolvimento

Antes de abrir uma issue, confira [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md). Relatos úteis incluem versão do Lumiria, modelo/versão do Android, URL ou site envolvido (sem cookies), formato escolhido e log de erro sem dados pessoais.

Pull requests devem explicar o problema, a solução, como testar e qualquer alteração de permissões, armazenamento, rede ou assinatura.

## Privacidade e segurança

- Cookies e credenciais não devem ser commitados nem anexados a issues.
- A keystore e senhas são tratadas como segredos de produção.
- `keystore.properties`, arquivos `.jks` e artefatos locais são ignorados pelo Git.
- O app precisa de acesso à rede para consultar mídia e atualizar `yt-dlp`.
- Downloads podem conter dados pessoais; escolha diretórios e compartilhamentos com cuidado.

## Licença e créditos

O código é distribuído sob [GNU GPL v3](LICENSE), respeitando as licenças dos componentes de terceiros. O projeto utiliza e agradece o trabalho de `yt-dlp`, Seal, Jetpack Compose, AndroidX, Kotlin, Koin, Room, OkHttp, Coil, SponsorBlock e demais bibliotecas listadas no app.
