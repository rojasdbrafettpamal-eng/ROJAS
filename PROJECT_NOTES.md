# Turbo Gamer para Android

## Compatibilidad objetivo
- Android 6.0 o posterior (objetivo probado pendiente)
- Android 14
- ABI incluida: `armeabi-v7a` (32 bits)

## Qué hace esta primera versión
La app muestra dos controles y envía broadcasts para que MacroDroid pueda reaccionar:
- Activar: `com.turbogamer.ACTIVATE`
- Desactivar: `com.turbogamer.DEACTIVATE`

Esta primera versión es un panel de control. No promete aumentar FPS ni cambia ajustes protegidos de Android. Las acciones reales se configuran en MacroDroid y deben poder revertirse con seguridad.

## Compilación
Cada push a `main`, o una ejecución manual de GitHub Actions, compila el APK de depuración con Gradle 8.7 y Android Gradle Plugin 8.6.1. El APK se publica como artefacto del workflow `Build Turbo Gamer APK`.

## Instalación
Descarga el artefacto `Turbo-Gamer-armeabi-v7a` desde la ejecución completada de GitHub Actions. Antes de instalar, verifica que el archivo sea el APK generado por este repositorio.
