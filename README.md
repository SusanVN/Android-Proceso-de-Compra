# Android – Proceso de Compra

## Descripción

Aplicación Android desarrollada en **Kotlin** que simula un **proceso de compra simple**, permitiendo al usuario ingresar sus datos personales, registrar un pedido y confirmar la información antes de finalizar.

El proyecto está enfocado en el uso de navegación entre pantallas, validación de formularios y diseño de interfaces utilizando **Material Design**.

---

## Funcionalidades

- Registro de datos del cliente
- Validación de campos obligatorios
- Registro de datos del pedido
- Confirmación final del pedido
- Navegación entre pantallas con `Intent`
- Mensajes informativos con `Snackbar`
- Interfaz moderna con Material Design

---

## Estructura del proyecto
```text
app/
├── manifests/
│ └── AndroidManifest.xml
│
├── kotlin+java/
│ └── com.otterdev.examen01
│ ├── MainActivity.kt
│ ├── DetallePedido.kt
│ └── Confirmacion.kt
│
├── res/
│ ├── layout/
│ │ ├── activity_main.xml
│ │ ├── activity_detalle_pedido.xml
│ │ └── activity_confirmacion.xml
│ │
│ ├── drawable/
│ ├── values/
│ │ ├── colors.xml
│ │ ├── strings.xml
│ │ └── themes.xml
│ │
│ └── xml/
│
└── Gradle Scripts/
├── build.gradle.kts
└── proguard-rules.pro
```
---
## Organización del proyecto

- Cada Activity representa una pantalla
- La navegación se realiza usando Intents
- Los datos se transfieren mediante putExtra()
- La lógica se mantiene dentro de cada Activity
- No se utiliza arquitectura MVVM ni capas adicionales
---
## Tecnologías utilizadas

Lenguaje: Kotlin
IDE: Android Studio
Diseño UI: XML + Material Design
Compatibilidad: Android API 26+
Componentes:
- ConstraintLayout
- MaterialToolbar
- TextInputLayout
- Snackbar
- Navegación: Intents

---
## Flujo de la aplicación

- El usuario ingresa sus datos en la pantalla principal
- Se validan los campos obligatorios
- Se envía la información a la pantalla de detalle
- El usuario confirma el pedido
- Se muestra un mensaje de confirmación

---
## Posibles mejoras futuras

- Implementar patrón MVVM
- Uso de ViewModel y LiveData
- Validaciones más avanzadas
- Persistencia de datos con Room
- Navegación con Navigation Component
