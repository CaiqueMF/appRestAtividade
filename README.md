# Gacha de Gatos

Aplicativo Android simples desenvolvido em **Kotlin** com o objetivo de demonstrar o uso de **APIs REST**, navegação entre múltiplas telas e persistência de dados locais.

A ideia do aplicativo é funcionar como uma espécie de **roleta (gacha) de gatos**, onde o usuário pode rolar imagens aleatórias de gatos e favoritar as imagens que mais gostar, criando uma galeria.


## Estrutura do Aplicativo

O aplicativo possui **3 telas principais**:

### Tela Inicial
- Permite acessar a roleta de gatos
- Permite acessar a galeria de favoritos

### Tela de Gato Aleatório
- Exibe uma imagem aleatória obtida via API
- Botão para rolar novas imagens
- Botão para favoritar a imagem atual

### Tela de Favoritos
- Exibe uma lista com os gatos favoritados
- Os dados referentes aos gatos favoritados é carregado localmente

---

## API REST Utilizada

Foi utilizada a **TheCatAPI**, uma API REST pública que fornece imagens aleatórias de gatos em formato JSON.

### Site oficial
https://thecatapi.com/

### Base URL

https://api.thecatapi.com/

### Rotas utilizadas

#### Buscar imagem aleatória de gato

GET /v1/images/search


Essa rota retorna uma lista contendo uma ou mais imagens aleatórias de gatos.

##### Exemplo de resposta:
```json
[
  {
    "id": "ebv",
    "url": "https://cdn2.thecatapi.com/images/ebv.jpg",
    "width": 176,
    "height": 540
  }
]
```

### persistencia local
As imagens de gatos favoritados são armazenadas localmente no dispositivo utilizando SharedPreferences, com os dados em formato JSON.


### Vídeo de Demonstração

https://youtube.com/shorts/9zClB_ggjCs
