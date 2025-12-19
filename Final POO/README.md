# Sistema de Clasificación de Animé

Proyecto final para la materia "Paradigma Orientado a Objetos". Es una aplicación de escritorio desarrollada en Java/Swing para gestionar un catálogo personal de animé.

## Características Principales

-   **Gestión de Catálogo**: Permite agregar, modificar y eliminar animes.
-   **Búsqueda y Filtrado**: Ofrece múltiples criterios para encontrar animes específicos (título, género, año, etc.).
-   **Listas Personalizadas**: Permite crear listas para organizar animes (ej. "Favoritos", "Pendientes").
-   **Estadísticas**: Muestra datos relevantes sobre el catálogo.
-   **Persistencia**: Guarda todos los datos en archivos locales para mantener la información entre sesiones.

## Estructura del Proyecto

El proyecto sigue una arquitectura por capas para separar responsabilidades:

-   `src/com/animeorganizer/model`: Clases del dominio (Anime, Genero, etc.).
-   `src/com/animeorganizer/repository`: Clases encargadas de la persistencia de datos.
-   `src/com/animeorganizer/service`: Lógica de negocio y casos de uso.
-   `src/com/animeorganizer/ui`: Interfaz gráfica de usuario (vistas y diálogos).
-   `src/com/animeorganizer/exception`: Excepciones personalizadas.
-   `src/com/animeorganizer/util`: Clases de utilidad (ej. generador de datos).

## Cómo Compilar y Ejecutar

### Requisitos

-   JDK (Java Development Kit) versión 11 o superior.

### Pasos

1.  Abre una terminal o línea de comandos en la raíz del proyecto.

2.  **Compilar el proyecto**:
    Ejecuta el siguiente comando para compilar todos los archivos fuente. Los archivos `.class` se guardarán en el directorio `bin`.

    ```bash
    javac -d bin -sourcepath src src/com/animeorganizer/Main.java
    ```

3.  **Ejecutar la aplicación**:
    Una vez compilado, ejecuta la aplicación con el siguiente comando:

    ```bash
    java -cp bin com.animeorganizer.Main
    ```

    La aplicación se iniciará y mostrará la ventana principal. La primera vez que se ejecute, se creará un catálogo de ejemplo con ~200 animes. Los datos se guardarán en los archivos `anime_catalog.dat` y `listas_catalog.dat`.
