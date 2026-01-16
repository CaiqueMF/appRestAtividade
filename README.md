# Gacha de Gatos

Aplicativo Android simples desenvolvido em **Kotlin** com o objetivo de demonstrar o uso de **APIs REST**, navegação entre múltiplas telas e persistência de dados locais.

A ideia do aplicativo é funcionar como uma espécie de **roleta (gacha) de gatos**, onde o usuário pode rolar imagens aleatórias de gatos e favoritar as imagens que mais gostar, criando uma galeria.


## Principais Mudanças no Código
### Substituição do SharedPreferences por SQLite

Anteriormente, os gatos favoritados eram armazenados utilizando `SharedPreferences`.

foi implementado o uso de **SQLite puro**, através das seguintes classes:

- `SQLiteOpenHelper` para criação e gerenciamento do banco de dados
- Tabela `favorite_cats` para armazenar os gatos favoritados
- Operações manuais de SQL (`INSERT`, `SELECT`, `DELETE`)



## Criação de um DAO Manual

Foi criado um DAO (Data Access Object) responsável por:

- Inserir gatos favoritos no banco
- Listar todos os gatos favoritados

Isso foi feito para evitar usar Room.


## Ajustes no Repository

O `CatRepository` passou a utilizar as funções do DAO.

## Uso de Coroutines e Threads de IO

Como o acesso ao SQLite não deve ocorrer na thread principal, todas as operações de leitura e escrita no banco foram movidas para `Dispatchers.IO`.

## Atualização da Tela de Favoritos com StateFlow

A tela de favoritos foi adaptada para utilizar `StateFlow`, isso se deu principalmente por contra da migração do `getFavorites` para fora da thread principal.

## Tecnologias Utilizadas

- Kotlin
- Android SDK
- Retrofit (API REST)
- SQLite (SQLiteOpenHelper)
- Coroutines
- StateFlow
- RecyclerView
- Glide

### Vídeo de Demonstração

https://youtube.com/shorts/91__x70INMk
