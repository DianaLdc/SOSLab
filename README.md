# SOS Lab 📱

Aplicación móvil desarrollada en **Kotlin** y **Jetpack Compose** para reportar fallas técnicas en los laboratorios de cómputo. Su propósito es facilitar a los estudiantes el registro de incidencias en los equipos, mediante una interfaz sencilla, navegación entre pantallas y mensajes que orientan al usuario durante el proceso.

## Descripción del proyecto  
SOS Lab permite al estudiante identificar el equipo que presenta problemas, describir la falla y visualizar una pantalla de confirmación al finalizar el reporte.  
El proyecto se centra en el diseño de interacción, la navegación entre pantallas, la gestión de eventos y la prevención de errores, buscando que el proceso sea claro, rápido y fácil de utilizar.

## Funcionalidades  
- **Identificación del equipo:** permite ingresar el código del equipo que presenta la falla.
- **Descripción de la incidencia:** permite continuar a la pantalla donde se selecciona el tipo de falla.
- **Navegación entre pantallas:** permite avanzar, regresar a la pantalla anterior y volver al inicio.
- **Validación de campos:** muestra mensajes cuando se intenta continuar sin ingresar los datos requeridos.
- **Selección del tipo de falla:** permite elegir una opción y actualiza el estado de la interfaz.
- **Prevención de errores:** impide avanzar cuando faltan datos obligatorios y limita el campo del equipo a números.    
- **Mensajes de ayuda:** informa al usuario qué necesita corregir para continuar.
- **Confirmación visual:** muestra una pantalla de reporte enviado con un indicador de éxito y un resumen de la incidencia.
- **Interfaz reactiva:** actualiza los controles según las acciones y los datos ingresados por el usuario.

## Tecnologías utilizadas

- **Kotlin:** lenguaje de programación.
- **Android Studio:** entorno de desarrollo.
- **Jetpack Compose:** construcción de interfaces de usuario declarativas.
- **Material 3:** componentes y estilos de interfaz.
- **Navigation Compose:** navegación entre pantallas mediante `NavController` y `NavHost`.
- **Git y GitHub:** control de versiones y alojamiento del código fuente.

## Flujo de la aplicación  
La aplicación cuenta con tres pantallas principales:  
1. **Inicio:** el usuario ingresa el número del equipo y continúa si el campo contiene información válida.
2. **Describir falla:** el usuario revisa el equipo seleccionado y selecciona el tipo de falla antes de reportarla.
3. **Reporte enviado:** se presenta una confirmación visual del envío junto con un resumen del reporte y un botón para regresar al inicio.

Flujo general:

`Inicio → Describir falla → Reporte enviado → Inicio`

También se permite regresar desde la pantalla de descripción a la pantalla inicial.

## Interacción y validaciones  
Para mejorar la experiencia de uso, se incorporan los siguientes mecanismos:

- Se valida que el número del equipo no esté vacío.
- Se eliminan los espacios sobrantes al procesar el código del equipo.
- Se restringe la entrada del carácter `/` en el campo del equipo para evitar problemas con las rutas de navegación.
- El botón para reportar permanece deshabilitado hasta seleccionar un tipo de falla.
- Se muestran mensajes de error junto a los campos que requieren corrección.
- La selección de opciones y los cambios de estado se reflejan visualmente en la interfaz.
- La pantalla de confirmación proporciona retroalimentación después del envío.

### Descripción de los archivos  
- `MainActivity.kt`: punto de entrada de la aplicación y configuración inicial de la interfaz.
- `AppNavigation.kt`: define la navegación entre las pantallas mediante Navigation Compose.
- `Screen.kt`: contiene las rutas utilizadas para identificar cada pantalla.
- `InicioScreen.kt`: implementa la pantalla inicial y la validación del número de equipo.
- `DescribirFallaScreen.kt`: contiene la interfaz para describir la incidencia, seleccionar el tipo de falla y regresar al inicio.
- `ReporteEnviadoScreen.kt`: presenta la confirmación visual y el resumen del reporte.
- `build.gradle.kts`: configura las dependencias y opciones de compilación del proyecto.

## Requisitos  
Para abrir y ejecutar el proyecto se recomienda contar con:  
- Android Studio instalado.
- El SDK de Android compatible con la configuración del proyecto.
- Kotlin y Gradle configurados mediante el proyecto.
- Un emulador Android o un dispositivo físico para ejecutar la aplicación.

## Instalación y ejecución  
1. Clona el repositorio:  
   ```bash
   git clone https://github.com/DianaLdc/SOSLab
   ```
2. Abre Android Studio.
3. Selecciona **Open** y elige la carpeta del proyecto `SOSLab`.
4. Espera a que finalice la sincronización de Gradle. 
5. Abre `AppNavigation.kt`, y en su Preview (`AppNavigationPreview`) activa **Interactive Mode** para probar el flujo completo.

## Convención de commits

Para mantener un historial claro, los mensajes de commit comienzan con un prefijo que indica el tipo de cambio, seguido de una frase corta que describe lo que se hizo.

| Prefijo | Cuándo se usa | Ejemplo |
|---|---|---|
| `feat:` | Se agrega una funcionalidad nueva | `feat: agregar historial de reportes` |
| `fix:` | Se corrige un error en el comportamiento | `fix: mostrar la falla elegida en la confirmación` |
| `docs:` | Se modifica solo la documentación | `docs: actualizar validaciones en el README` |
| `style:` | Cambios de formato que no alteran el funcionamiento (espacios, sangría, comas) | `style: corregir sangría en AppNavigation` |
| `refactor:` | Se reordena el código sin cambiar lo que hace | `refactor: separar la validación del equipo en una función` |
 
 ## Contexto académico

Proyecto desarrollado como parte de la asignatura **Interacción Humano Computador**

**Institución:** Universidad Nacional de San Agustín de Arequipa (UNSA)  
**Escuela profesional:** Ingeniería de Sistemas  
**Periodo académico:** 2026-B

## Mejoras futuras  
- Guardar los reportes en una base de datos.
- Generar tickets únicos para cada incidencia. 
- Incorporar un historial de reportes.
- Añadir estados de seguimiento de las incidencias.
- Implementar un servicio backend para que el personal responsable pueda gestionar los reportes.  

Estas mejoras se consideran propuestas futuras y no funcionalidades actualmente confirmadas.

## Capturas

### Versión 1

| Inicio | Describir falla | Reporte enviado |
|---|---|---|
| ![Pantalla de inicio](recursos/v1/01-inicio.png) | ![Pantalla de describir falla](recursos/v1/02-decribir-falla.png) | ![Pantalla de reporte enviado](recursos/v1/03-reporte-enviado.png) | 

## Autoras  
- Diana Rocio Ramos Rodrigo
- Alexandra Martel Gallegos

## Licencia  
Este proyecto se desarrolla con fines académicos.
