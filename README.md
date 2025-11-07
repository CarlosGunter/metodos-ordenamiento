# Métodos de Ordenamiento

Mono-repositorio con proyectos que implementan algoritmos de ordenamiento: Burbuja y QuickSort.

## Resumen

Este repositorio contiene dos proyectos Java de ejemplo creados originalmente con NetBeans:

- `Burbuja/` — proyecto Maven que implementa el algoritmo Bubble Sort.
- `QuickSort/` — proyecto Ant que implementa QuickSort.

Estructura

- `Burbuja/` — contiene `pom.xml`, `src/`, `nbproject/`, etc.
- `QuickSort/` — contiene `build.xml`, `src/`, `nbproject/`, etc.

Archivos añadidos

- `.gitignore` — reglas globales para el monorepo (IDE, OS, artefactos de build).
- `Burbuja/.gitignore`, `Burbuja/README.md` — ignores y README del subproyecto.
- `QuickSort/.gitignore`, `QuickSort/README.md` — ignores y README del subproyecto.

Cómo compilar cada subproyecto

- Burbuja (Maven):

```powershell
# Desde la raíz del monorepo
mvn -f .\Burbuja\pom.xml clean package
```

- QuickSort (Ant):

```powershell
# Desde la raíz del monorepo
cd .\QuickSort
ant
# o si quieres ejecutar desde la raíz especificando buildfile:
ant -f .\QuickSort\build.xml
```
