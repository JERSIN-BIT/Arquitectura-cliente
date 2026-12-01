# Walkthrough - Implementación de los 7 Ejercicios Prácticos (Independientes)

Se han implementado los **7 ejercicios prácticos** de Arquitectura Cliente/Servidor (SENA - Instructor Raúl Gómez) de manera completamente independiente y modular.

## Cambios Realizados

### 1. Dependencias y Configuración
- **Volley (`1.2.1`)** y **RecyclerView (`1.3.2`)** agregados en `build.gradle.kts`.
- **Permisos de Internet** (`android.permission.INTERNET`) y configuración de seguridad de red (`network_security_config.xml` para emulador local `10.0.2.2`) agregados en `AndroidManifest.xml`.
- Registro de todas las actividades independientes en `AndroidManifest.xml`.

### 2. Ejercicios Prácticos Implementados (Independientes)

| Ejercicio | Actividad | Descripción y Endpoints |
| :--- | :--- | :--- |
| **Ejercicio 1** | [Ejercicio1Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio1Activity.kt) | Petición GET con Volley a `https://jsonplaceholder.typicode.com/users` para listar nombres y correos en un `TextView`. |
| **Ejercicio 2** | [Ejercicio2Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio2Activity.kt) | Petición POST a `https://jsonplaceholder.typicode.com/posts` con campos `EditText` y visualización de ID generado. |
| **Ejercicio 3** | [Ejercicio3Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio3Activity.kt) | Demostración de PUT (reemplazo total) vs PATCH (modificación parcial) en `https://jsonplaceholder.typicode.com/posts/1`. |
| **Ejercicio 4** | [Ejercicio4Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio4Activity.kt) | Petición DELETE a `https://jsonplaceholder.typicode.com/posts/1` con confirmación en pantalla. |
| **Ejercicio 5** | [Ejercicio5Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio5Activity.kt) | Petición GET a `https://rickandmortyapi.com/api/character` combinada con `ImageRequest` de Volley para descargar y mostrar la imagen del primer personaje. |
| **Ejercicio 6** | [Ejercicio6Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio6Activity.kt) | Galería de personajes en `RecyclerView` (`CharacterAdapter`) con descarga de imágenes y navegación a `DetailActivity` para visualización en grande. |
| **Ejercicio 7** | [Ejercicio7Activity.kt](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/java/com/example/arquitecturacliente/Ejercicio7Activity.kt) | Gestión CRUD de libros conectada a servidor local (`http://10.0.2.2:3000/libros` con GET, POST, PUT, PATCH, DELETE). |

## Validación y Pruebas

- **Compilación**: El proyecto compila exitosamente (`BUILD SUCCESSFUL`) con `compileSdk 37` y `targetSdk 37`.
- **Independencia**: Cada ejercicio cuenta con su propia Actividad y Layout XML, permitiendo ejecutarlos de forma totalmente autónoma (puede configurar cualquiera como actividad principal en el `AndroidManifest.xml` si desea probarla de inmediato).
