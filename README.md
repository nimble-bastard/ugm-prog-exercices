# Ejercicios de Java: mi primer Dev Container

Este proyecto reúne ejercicios básicos de programación de la universidad UGM. Los ejercicios son sencillos; lo nuevo para mí fue preparar el entorno: es mi primera vez usando **Dev Containers**.

Mi objetivo era abrir el proyecto en VS Code y compilarlo con **Maven y JDK 25** sin tener que instalar esas herramientas por separado en mi equipo. La configuración está en [`.devcontainer/devcontainer.json`](.devcontainer/devcontainer.json). Mis archivos siguen en el equipo; Java y Maven se ejecutan dentro del contenedor.

## Requisitos e instalación

1. Instala [VS Code](https://code.visualstudio.com/download) y [Docker Engine](https://docs.docker.com/engine/install/) siguiendo las instrucciones para tu distribución de Linux.
2. Inicia el servicio de Docker. Si tu distribución usa **OpenRC**, ejecuta `sudo rc-service docker start`.
3. En una terminal de tu equipo, ejecuta `docker run --rm hello-world` **sin `sudo`**. Si aparece `Hello from Docker!`, Docker está listo para que VS Code lo use con tu usuario.
4. En VS Code, pulsa **Ctrl+Shift+X**, busca **Dev Containers** e instala la extensión publicada por **Microsoft**.

No necesitas instalar Java ni Maven en tu equipo: el contenedor del proyecto ya incluye **JDK 25 y Maven**.

## Cómo usar el Dev Container

1. Abre en VS Code la carpeta que contiene `pom.xml`.
2. Pulsa **Ctrl+Shift+P** y selecciona **Dev Containers: Reopen in Container**. La primera vez puede tardar unos minutos porque Docker descarga la imagen.
3. Cuando VS Code indique **Dev Container** en la esquina inferior izquierda, abre **Terminal → Nueva terminal**. Esa terminal se ejecuta dentro del contenedor. Prueba:

   ```bash
   mvn -version
   mvn test
   ```

   El primer comando debe mostrar que Maven usa Java 25. El segundo compila el proyecto y ejecuta las pruebas si las hay. Si todo va bien, verás `BUILD SUCCESS`.

Si cambias [`.devcontainer/devcontainer.json`](.devcontainer/devcontainer.json), abre la paleta con **Ctrl+Shift+P** y ejecuta **Dev Containers: Rebuild Container** para aplicar los cambios.
