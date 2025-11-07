# Burbuja

Proyecto Java (Bubble Sort) creado con NetBeans.

Descripción
Implementación del algoritmo de ordenamiento "Burbuja" (Bubble Sort) en Java.

Estructura relevante
- `pom.xml` — proyecto Maven
- `src/main/java/` — código fuente
- `src/test/java/` — pruebas
- `nbproject/` — archivos de NetBeans

Cómo compilar
- Desde NetBeans: abrir el proyecto y usar "Clean and Build".
- Desde línea de comandos (Maven):

```powershell
mvn clean package
```

Cómo ejecutar
- Si el build genera un JAR ejecutable en `target/`:

```powershell
java -jar target/<artifactId>-<version>.jar
```

- También puedes ejecutar con Maven especificando la clase principal (reemplaza la clase por la correcta si difiere):

```powershell
mvn exec:java -Dexec.mainClass="burbuja.Main"
```
