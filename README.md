# Proyecto Alumnos

Este es un proyecto de ejemplo desarrollado para la materia **Móviles** del **Tercer año** de la carrera de Desarrollo de Software.

## Descripción

La aplicación permite gestionar y buscar información de alumnos. Actualmente, cuenta con una lista precargada de alumnos y una funcionalidad de búsqueda por nombre.

## Características

- **Arquitectura MVVM**: Utiliza `ViewModel` y `LiveData` para separar la lógica de negocio de la interfaz de usuario.
- **View Binding**: Implementado para una interacción más segura y sencilla con las vistas.
- **Navegación entre Activities**: Al encontrar un alumno, la aplicación navega a una segunda pantalla enviando el objeto `Alumno` mediante `Serializable`.
- **Lenguaje**: Desarrollado íntegramente en **Java**.

## Estructura del Proyecto

- `Alumno.java`: Clase de modelo que representa a un estudiante (Nombre, Apellido, Email).
- `AlumnosViewModel.java`: Contiene la lógica de búsqueda y la lista de alumnos.
- `MainActivity.java`: Pantalla principal donde se realiza la búsqueda.
- `SegundaActivity.java`: Pantalla que muestra los detalles del alumno encontrado.

## Configuración Especial

Debido a que la ruta del proyecto contiene caracteres no ASCII (`año`), se ha añadido la siguiente línea en `gradle.properties` para permitir la compilación en Windows:
```properties
android.overridePathCheck=true
```
