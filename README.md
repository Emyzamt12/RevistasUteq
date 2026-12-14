# Revistas UTEQ

Aplicación móvil **Android** para consultar revistas científicas, ediciones y artículos recientes publicados por la **Universidad Técnica Estatal de Quevedo (UTEQ)**.

## Vistas principales

| Revistas científicas | Ediciones recientes | Artículos recientes |
| :---: | :---: | :---: |
| ![Revistas científicas](Revistas.jpeg) | ![Ediciones recientes](Ediciones.jpeg) | ![Artículos recientes](Articulos.jpeg) |

---

## Funcionalidades principales

A partir de las pantallas visibles en el emulador, la aplicación incluye tres secciones principales en su barra de navegación inferior y actualización manual:

* **Revistas científicas:** listado de revistas editadas por la UTEQ (por ejemplo, *Revista de Ciencias Sociales y Económicas*, *Ciencia y Tecnología* y *Revista InGenio*) con su descripción breve, contador de revistas disponibles, opción para tocar y actualizar, y acceso a **Ver ediciones**.
* **Ediciones recientes:** listado de volúmenes y números publicados (por ejemplo, Vol. 10 Núm. 2 (2026), Vol. 10 Núm. 1 (2026) y Vol. 9 Núm. 2 (2025)), con fecha de publicación, enlace DOI y acción **Ver artículos**.
* **Artículos recientes:** listado de artículos con sección, título, autores, fecha de publicación, enlace DOI y botones para **Descargar PDF** y **Ver HTML**.

---

## Estructura visible del proyecto

* `app/src/main/AndroidManifest.xml`: configura la etiqueta `"Revistas UTEQ"`, el tema `@style/Theme.RevistasUTEQ` y actividades como `.HtmlActivity`, `.PubsActivity`, `.IssuesActivity` y `.RevistasActivity`.
* `app/src/main/kotlin+java/`: código fuente de la aplicación *(lenguaje exacto y estructura interna por completar)*.
* `app/src/main/res/`: recursos visuales, temas y layouts.
* `app/keepRules` y `Gradle Scripts`: configuración de compilación y dependencias de Gradle.

---

## Requisitos y ejecución

1. Abrir el proyecto (`RevistaUTEQ1`) en **Android Studio**.
2. Sincronizar **Gradle** y esperar a que se resuelvan las dependencias *(versiones de Android Gradle Plugin, SDK mínimo/objetivo y librerías por completar)*.
3. Ejecutar el módulo `app` en un emulador (como *Medium Phone API 37.0*) o dispositivo físico Android.

---

## Por completar en este README

* Lenguaje principal (`Kotlin` o `Java`) y arquitectura utilizada.
* Fuente de datos / API o sistema OJS (Open Journal Systems) de donde se obtienen revistas, ediciones, PDFs y vistas HTML.
* Permisos declarados en `AndroidManifest.xml` (por ejemplo, acceso a internet o almacenamiento para descargas) y configuración de red/HTTPS.
* Instrucciones de instalación, licencia y autores/equipo de desarrollo.
```[cite: 1, 2, 3]

Solo asegúrate de que `Revistas.jpeg`, `Ediciones.jpeg` y `Articulos.jpeg` estén en la raíz de tu repositorio (o ajusta su ruta relativa en la tabla si los guardas en una carpeta como `screenshots/`).
