# Diagramas UML del Proyecto (PlantUML)

Este archivo contiene los diagramas UML de clases y de secuencia para el proyecto "Organizador de Animé".
Los diagramas están escritos en formato PlantUML. Para visualizarlos correctamente en VS Code, se recomienda instalar la extensión "PlantUML" de `jebbs.plantuml`.

## 1. Diagrama de Clases

Este diagrama muestra la estructura estática del sistema, las clases principales, sus relaciones y cómo se organizan en capas (UI, Servicio, Repositorio, Modelo).

```plantuml
@startuml
!theme plain

package ui {
    class Main {
        + {static} main(String[] args)
    }
    class MainFrame {
        - animeService: IAnimeService
        - listaService: IListaService
    }
    class ListaManagerDialog {
        - listaService: IListaService
        - animeService: IAnimeService
    }
    class AnimeFormDialog
}

package service {
    interface IAnimeService {
        + agregarAnime(Anime)
        + modificarAnime(Anime)
        + getCatalogo()
    }
    class AnimeServiceImpl {
        - animeRepository: IAnimeRepository
    }
    interface IListaService {
        + crearLista(String)
        + agregarAnimeALista(String, String)
        + quitarAnimeDeLista(String, String)
    }
    class ListaServiceImpl {
        - listaRepository: IListaRepository
        - animeRepository: IAnimeRepository
    }
}

package repository {
    interface IAnimeRepository {
        + guardar(Anime)
        + buscarPorTitulo(String)
        + listarTodos()
    }
    interface IListaRepository {
        + guardar(ListaPersonalizada)
        + listarTodas()
    }
    abstract class "BaseRepository<T>" as BaseRepository {
        # items: List~T~
        # cargarDesdeArchivo()
        # escribirEnArchivo()
    }
    class AnimeRepositoryImpl
    class ListaRepositoryImpl
}

package model {
    class Anime {
        - titulo: String
        - generos: Set~Genero~
    }
    class ListaPersonalizada {
        - nombre: String
        - animes: ArrayList~Anime~
        + agregarAnime(Anime)
        + quitarAnime(Anime)
    }
    enum Genero
    enum Estado
}

' --- Relaciones ---
Main --> MainFrame : crea
MainFrame .> IAnimeService : usa
MainFrame .> IListaService : usa
MainFrame o-- ListaManagerDialog
MainFrame o-- AnimeFormDialog

AnimeServiceImpl .u.|> IAnimeService
AnimeServiceImpl --> IAnimeRepository

ListaServiceImpl .u.|> IListaService
ListaServiceImpl --> IListaRepository
ListaServiceImpl --> IAnimeRepository

AnimeRepositoryImpl --|> BaseRepository
AnimeRepositoryImpl .u.|> IAnimeRepository
ListaRepositoryImpl --|> BaseRepository
ListaRepositoryImpl .u.|> IListaRepository

ListaPersonalizada "1" -- "*" Anime : contiene
Anime "1" -- "*" Genero
Anime "1" -- "1" Estado
@enduml
```

## 2. Diagrama de Secuencia

Este diagrama ilustra el caso de uso clave: **"Agregar un animé a una lista personalizada"**.

```plantuml
@startuml
actor User

participant "dialog:ListaManagerDialog" as D
participant "service:IListaService" as S
participant "impl:ListaServiceImpl" as LS
participant "listRepo:IListaRepository" as LR
participant "animeRepo:IAnimeRepository" as AR
participant "lista:ListaPersonalizada" as L

User -> D: Clic en "Agregar Anime"
activate D

D -> S: agregarAnimeALista("Mi Lista", "Death Note")
activate S

S -> LS: agregarAnimeALista("Mi Lista", "Death Note")
activate LS

LS -> LR: listarTodas()
activate LR
LR --> LS: List<ListaPersonalizada>
deactivate LR

LS -> AR: buscarPorTitulo("Death Note")
activate AR
AR --> LS: Optional<Anime>
deactivate AR

LS -> L: agregarAnime(anime)
activate L
deactivate L

LS -> LR: guardar(listaActualizada)
activate LR
LR --> LS: void
deactivate LR

LS --> S: void
deactivate LS

S --> D: void
deactivate S

D --> User: Muestra mensaje "Animé agregado"
deactivate D
@enduml
```
