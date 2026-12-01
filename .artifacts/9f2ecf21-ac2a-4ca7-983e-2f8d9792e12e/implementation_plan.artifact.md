# Implementación de los 7 Ejercicios Prácticos - Independientes (SENA - Instructor Raúl Gómez)

Este plan detalla la implementación de los 7 ejercicios prácticos solicitados de forma **independiente** (sin menú principal de navegación), permitiendo ejecutar y probar cada ejercicio directamente en `MainActivity` o en su propia actividad autónoma.

## User Review Required

> [!IMPORTANT]
> - Se añadirá la librería **Volley** (`com.android.volley:volley:1.2.1`) y permisos de Internet en `build.gradle.kts` y `AndroidManifest.xml`.
> - Cada ejercicio se estructurará para funcionar de manera independiente (sin panel de navegación central). Se proveerá el código completo y listo para ejecutar de cada ejercicio en `MainActivity.kt` (con comentarios o instrucciones para alternar entre ellos, o actividades independientes).

## Proposed Changes

### Dependencias y Configuración
#### [MODIFY] [build.gradle.kts](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/build.gradle.kts)
- Añadir dependencia de Volley (`implementation("com.android.volley:volley:1.2.1")`).

#### [MODIFY] [AndroidManifest.xml](file:///C:/Users/Jersin%20Benavides/AndroidStudioProjects/Arquitecturacliente/app/src/main/AndroidManifest.xml)
- Agregar `<uses-permission android:name="android.permission.INTERNET" />`.
- Configurar `networkSecurityConfig` para peticiones locales (Ejercicio 7).

---

### Implementación de los 7 Ejercicios (Independientes)
Se proporcionará la implementación completa y autónoma para cada ejercicio (diseño XML + código Kotlin en `MainActivity.kt` o clases independientes), ajustada exactamente a las diapositivas del SENA:
1. **Ejercicio 1:** Petición GET con Volley a `https://jsonplaceholder.typicode.com/users` mostrando los nombres de usuarios en un `TextView`.
2. **Ejercicio 2:** Petición POST a `https://jsonplaceholder.typicode.com/posts` con campos `EditText` (nombre/correo) y visualización de "Usuario creado con ID: X".
3. **Ejercicio 3:** Botones PUT y PATCH para `https://jsonplaceholder.typicode.com/posts/1` y visualización del JSON actualizado.
4. **Ejercicio 4:** Petición DELETE a `https://jsonplaceholder.typicode.com/posts/1` con botón de eliminación.
5. **Ejercicio 5:** Petición GET a `https://rickandmortyapi.com/api/character`, extracción de especie/nombre y descarga de imagen con `ImageRequest` de Volley en `ImageView`.
6. **Ejercicio 6:** Mini galería con `RecyclerView` consumiendo `https://rickandmortyapi.com/api/character` y `DetailActivity` para ver imagen en grande.
7. **Ejercicio 7:** App de gestión de libros conectada a servidor local (`http://10.0.2.2:3000/libros`) con operaciones GET, POST, PUT/PATCH y DELETE.

## Verification Plan

### Automated Tests
- Compilación exitosa del proyecto con `gradle_build`.
