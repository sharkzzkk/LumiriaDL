
## Configuração automática no Termux

Com `gh auth login` já concluído, execute na raiz do projeto:

```sh
pkg install git gh openjdk-21 coreutils
bash setup-signing.sh
```

O script `setup-signing.sh` detecta `sharkzzkk/LumiriaDL` pelo remoto Git, gera ou reutiliza a keystore em `~/.config/lumiria/`, cria o `keystore.properties` local (ignorado pelo Git) e envia os quatro secrets ao GitHub com `gh secret set`. A keystore nunca é adicionada ao repositório.

Para usar outro destino sem alterar o script:

```sh
GH_REPO=owner/repository bash setup-signing.sh
```
