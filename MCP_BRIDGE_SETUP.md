# Android MCP Bridge

El proyecto se mantiene en la rama `mcp-bridge` para no modificar Turbo Gamer en `main`.

## Compilar APK
1. Abre **Actions** en GitHub.
2. Selecciona **Build Android MCP Bridge APK**.
3. Abre la ejecución más reciente y espera a que termine en verde.
4. En **Artifacts**, descarga `Android-MCP-Bridge-armeabi-v7a`.

El proyecto Android usa código Kotlin/Java sin bibliotecas nativas específicas de CPU; el APK puede ejecutarse en Android ARM de 32 bits (`armeabi-v7a`). La compatibilidad final debe probarse en el ZTE.

## Alojar el servidor MCP
GitHub guarda el código y ejecuta la compilación, pero GitHub Pages no mantiene un proceso Node.js. El archivo `render.yaml` prepara el despliegue en Render:
1. Importa el repositorio `rojasdbrafettpamal-eng/ROJAS` en Render.
2. Selecciona la rama `mcp-bridge` y aplica el Blueprint `render.yaml`.
3. Render generará dos secretos distintos: `MCP_BEARER_TOKEN` y `PHONE_BEARER_TOKEN`.
4. Cuando el servicio esté activo, la dirección MCP será `https://TU-SERVICIO/mcp`; copia los tokens desde la configuración privada del servicio.

No publiques ni pegues los tokens en el repositorio o en el chat. El servicio gratuito puede suspenderse por inactividad; mientras la app Android esté abierta y conectada, realizará sondeos periódicos.

## Seguridad y límites
La app accede solo a la carpeta elegida mediante el selector SAF. Las solicitudes de creación requieren aprobación en el teléfono. Esta versión no sobrescribe ni elimina archivos y no ejecuta archivos. Aún requiere pruebas en el dispositivo y revisión de seguridad antes de usarla con información importante.
