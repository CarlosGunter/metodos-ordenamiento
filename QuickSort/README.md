 # QuickSort

 Proyecto Java (QuickSort) creado con NetBeans (Ant).

 Descripción

 Implementación del algoritmo de ordenamiento QuickSort en Java.

 Estructura relevante

 - `build.xml` — script Ant
 - `src/` — código fuente
 - `build/` — artefactos de compilación (generados)
 - `nbproject/` — archivos de NetBeans

 Cómo compilar

 - Desde NetBeans: abrir el proyecto y usar "Clean and Build".
 - Desde línea de comandos (Ant):

 ```powershell
 ant
 ```

 O para generar JAR (si está configurado en `build.xml`):

 ```powershell
 ant jar
 ```

 Cómo ejecutar

 - Ejecutar la clase principal directamente (ajusta el paquete/nombre de la clase si difiere):

 ```powershell
 java -cp build/classes quicksort.Main
 ```

 - O ejecutar el JAR en `dist/` si el build lo produce:

 ```powershell
 java -jar dist/<nombre>.jar
 ```

