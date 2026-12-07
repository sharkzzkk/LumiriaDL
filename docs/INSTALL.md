# Instalação e primeiros passos

## Requisitos do aparelho

O APK oficial atual exige Android 7.0 ou superior e é compilado para `arm64-v8a`. A maioria dos aparelhos Android modernos usa essa arquitetura. Aparelhos antigos ou com somente `armeabi-v7a`, `x86` ou `x86_64` precisam de uma build compatível diferente.

## Instalação do APK

1. Abra a página de [Releases](https://github.com/sharkzzkk/LumiriaDL/releases).
2. Baixe o APK da versão desejada.
3. Confira o SHA-256 usando `SHA256SUMS.txt`, se necessário.
4. Abra o APK e permita instalação pela fonte solicitada pelo Android.
5. Conclua a instalação.

O Android pode bloquear uma instalação sobre outro pacote se a versão instalada tiver sido assinada por uma keystore diferente. Nesse caso, preserve a instalação existente ou desinstale-a antes de instalar uma build assinada com outra chave.

## Primeiro download

1. Abra o Lumiria e cole uma URL ou compartilhe um link para o app.
2. Aguarde a leitura das informações da mídia.
3. Escolha vídeo, áudio, qualidade, formato, legendas e pasta de destino.
4. Inicie o download e acompanhe o progresso na aba de downloads/notificações.
5. Abra o arquivo pelo histórico quando terminar.

## Downloads em segundo plano

Para downloads longos, permita notificações e configure o uso de bateria do Lumiria como **Sem restrições** nas configurações do Android. Fabricantes podem encerrar serviços em segundo plano agressivamente.

## Armazenamento

Use as pastas de Download/Documentos sugeridas pelo Android. Em versões recentes, o sistema aplica armazenamento com escopo e pode bloquear diretórios arbitrários. Se um diretório não funcionar, selecione-o novamente pelo seletor de pastas do sistema.

## Cookies

Alguns sites exigem login. Se usar cookies, exporte-os no formato Netscape para um arquivo local e importe pelo menu de rede do app. Nunca compartilhe `cookies.txt`, logs contendo cookies ou URLs privadas.

## Diagnóstico rápido

### O APK não instala

- Confirme Android 7.0+.
- Confirme que o aparelho é `arm64-v8a`.
- Verifique se há espaço livre.
- Remova uma instalação antiga assinada com outra chave apenas se você aceitar perder os dados do app.

### O download falha

- Atualize o `yt-dlp` dentro das configurações.
- Teste a URL no navegador.
- Verifique rede, VPN, DNS e limite de velocidade.
- Para conteúdo autenticado, configure cookies.
- Copie o relatório de erro sem incluir tokens, cookies ou dados pessoais.

### O app é encerrado em segundo plano

Desative a otimização de bateria para o Lumiria e permita notificações. Em alguns aparelhos também é necessário autorizar execução automática.
