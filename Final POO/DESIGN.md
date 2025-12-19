# Documento de Diseño: Sistema de Clasificación de Animé

## 1. Descripción del Problema y Objetivos

El objetivo es desarrollar una aplicación de escritorio en Java/Swing para que un usuario pueda gestionar y clasificar su catálogo personal de animé. El foco principal del proyecto es el diseño de software, aplicando correctamente los conceptos de POO, patrones GRASP y principios SOLID para lograr un sistema robusto, mantenible y con bajo acoplamiento.

## 2. Modelo de Dominio

### Entidades Principales

-   **Anime**: Representa una serie o película de animé. Contiene atributos como título, año, estudio, capítulos, estado, calificación y géneros. Es la entidad central del modelo.
-   **Genero**: Enumeración que define los posibles géneros de un animé (SHONEN, FANTASY, etc.).
-   **Estado**: Enumeración que define el estado de visualización de un animé (POR_VER, VIENDO, etc.).
-   **ListaPersonalizada**: Representa una colección de animes creada por el usuario (ej. "Favoritos"). Tiene un nombre y una lista de referencias a objetos `Anime`.

### Diagrama de Clases (PlantUML)

```plantuml
@startuml
' --- Paquetes ---
package "model" {
  class Anime {
    -titulo: String
    -anioLanzamiento: int
    -estudio: String
    -cantidadCapitulos: int
    -calificacion: int
    +equals(o: Object): boolean
    +hashCode(): int
  }

  enum Genero {
    SHONEN, SHOJO, SEINEN, ...
  }

  enum Estado {
    POR_VER, VIENDO, FINALIZADO, ...
  }

  class ListaPersonalizada {
    -nombre: String
  }

  ' --- Relaciones del Modelo ---
  Anime o-- Estado
  Anime "1" *-- "1..*" Genero
  ListaPersonalizada "1" o-- "0..*" Anime
}

package "repository" {
  interface IAnimeRepository {
    +guardar(anime: Anime): void
    +listarTodos(): List<Anime>
    ...
  }
  interface IListaRepository {
     +guardar(lista: ListaPersonalizada): void
     ...
  }

  class AnimeRepositoryImpl implements IAnimeRepository
  class ListaRepositoryImpl implements IListaRepository
}

package "service" {
    interface IAnimeService {
        +agregarAnime(anime: Anime): void
        +filtrar(...): List<Anime>
        ...
    }
    interface IListaService {
        +crearLista(nombre: String): void
        ...
    }
    class AnimeServiceImpl implements IAnimeService
    class ListaServiceImpl implements IListaService
}

package "ui" {
  class MainFrame
  class AnimeFormDialog
  class ListaManagerDialog
}

' --- Relaciones entre capas ---
MainFrame --> IAnimeService
MainFrame --> IListaService

AnimeServiceImpl ..> IAnimeRepository
ListaServiceImpl ..> IListaRepository
ListaServiceImpl ..> IAnimeRepository

IAnimeService <.. AnimeServiceImpl
IListaService <.. ListaServiceImpl
IAnimeRepository <.. AnimeRepositoryImpl
IListaRepository <.. ListaRepositoryImpl

@enduml
```

## 3. Diagramas de Secuencia (PlantUML)

### Caso de Uso: "Registrar nuevo animé"

```plantuml
@startuml
actor Usuario
participant "MainFrame" as UI
participant "AnimeFormDialog" as Dialog
participant "animeService: IAnimeService" as Service
participant "animeRepo: IAnimeRepository" as Repo

Usuario -> UI: Clic en "Agregar"
activate UI
UI -> Dialog: new AnimeFormDialog()
activate Dialog
Dialog --> Usuario: Muestra formulario
Usuario -> Dialog: Ingresa datos y confirma
Dialog -> Service: agregarAnime(anime)
activate Service
Service -> Repo: buscarPorTitulo(titulo)
activate Repo
Repo --> Service: Optional<Anime> (vacío)
deactivate Repo
Service -> Repo: guardar(anime)
activate Repo
Repo --> Service: void
deactivate Repo
Service --> Dialog: void
deactivate Service
Dialog -> UI: dispose()
deactivate Dialog
UI -> Service: getCatalogo()
activate Service
Service -> Repo: listarTodos()
activate Repo
Repo --> Service: List<Anime>
deactivate Repo
Service --> UI: List<Anime>
deactivate Service
UI -> UI: refrescarTabla()
deactivate UI
@enduml
```

### Caso de Uso: "Aplicar un filtro y mostrar resultados"

```plantuml
@startuml
actor Usuario
participant "MainFrame" as UI
participant "animeService: IAnimeService" as Service
participant "animeRepo: IAnimeRepository" as Repo

Usuario -> UI: Selecciona Género y Calificación
Usuario -> UI: Clic en "Aplicar Filtros"
activate UI
UI -> Service: filtrar(genero, null, calificacionMin, null, null)
activate Service
Service -> Repo: listarTodos()
activate Repo
Repo --> Service: List<Anime>
deactivate Repo
Service -> Service: Procesa la lista en memoria
Service --> UI: List<Anime> (filtrada)
deactivate Service
UI -> UI: refrescarTabla(listaFiltrada)
deactivate UI
@enduml
```

## 4. Aplicación de GRASP y SOLID

-   **Information Expert**: La clase `Anime` es experta en su propia información y validaciones (ej. `setCalificacion` valida el rango).
-   **Creator**: `AnimeRepositoryImpl` es responsable de "crear" (cargar) la lista de animes desde el archivo, ya que tiene la información necesaria para hacerlo.
-   **Controller**: `AnimeServiceImpl` actúa como un controlador de casos de uso. Recibe las peticiones de la UI (`MainFrame`) y coordina las acciones con el repositorio.
-   **Low Coupling & High Cohesion**:
    -   El acoplamiento es bajo porque las capas se comunican a través de interfaces (`IAnimeService`, `IAnimeRepository`). La UI no conoce la implementación de la persistencia.
    -   La cohesión es alta. `AnimeRepositoryImpl` solo se ocupa de persistir animes. `AnimeServiceImpl` solo de la lógica de negocio. `MainFrame` solo de la presentación.
-   **SRP (Single Responsibility Principle)**: Cada clase tiene una única responsabilidad bien definida (ver "Low Coupling & High Cohesion").
-   **OCP (Open/Closed Principle)**: El método `ordenar` en `AnimeServiceImpl` recibe un `Comparator`. Esto permite añadir nuevos criterios de ordenamiento sin modificar el código del servicio.
-   **ISP (Interface Segregation Principle)**: Se definen interfaces específicas para cada necesidad (`IAnimeService`, `IListaService`), en lugar de una única interfaz "manager" gigante.
-   **DIP (Dependency Inversion Principle)**: Las clases de alto nivel (`AnimeServiceImpl`, `MainFrame`) dependen de abstracciones (`IAnimeRepository`, `IAnimeService`), no de implementaciones concretas. La creación de objetos se delega a la clase `Main` (inyección de dependencias manual).
-   **Pure Fabrication**: La clase `Main` es una fabricación pura. Su propósito es ensamblar e iniciar la aplicación. `SampleDataGenerator` es otra, creada para una necesidad técnica (poblar datos).
-   **Polymorphism**: Aunque no se usa herencia compleja, el polimorfismo se aplica al depender de interfaces. Una `MainFrame` usa un `IAnimeService`, sin importar si la implementación es `AnimeServiceImpl` o una de prueba (`TestAnimeService`).
-   **Protected Variations**: El uso de `IAnimeRepository` protege al servicio de cambios en la implementación de la persistencia. Si mañana se cambia de archivos serializados a una base de datos, `AnimeServiceImpl` no necesita ser modificado.
