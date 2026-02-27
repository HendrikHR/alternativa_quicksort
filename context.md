\# PROMPT usado con ChatGPT para generar el código

Actúe como docente y desarrollador senior en Java.

Necesito resolver este ejercicio académico:

“Una alternativa para el algoritmo de partición del ordenamiento QuickSort es seleccionar el pivote en la posición media del arreglo/subarreglo. Investigue cuál es esta alternativa e impleméntela en Java. Como evidencia, realice las mismas pruebas del algoritmo original y compare ambos resultados (compare las dos gráficas obtenidas). Explique si existe alguna diferencia importante. Entrega: 1 archivo .java, 1 gráfica en PDF, y 1 archivo .MD con el texto usado con ChatGPT para generar el código.”

DEFINICIÓN DE LA COMPARACIÓN (OBLIGATORIO)  
\- QuickSort ORIGINAL: pivote = último elemento del subarreglo (Lomuto).  
\- QuickSort ALTERNATIVO: pivote = elemento de la posición media (mid index) del subarreglo.  
 Para mantener la partición Lomuto, se permite mover el pivote a la posición final antes de particionar.

REQUERIMIENTOS DEL CÓDIGO  
1) Debe incluir ambas implementaciones dentro del mismo archivo .java:  
  - quickSortLastPivot(...)  // original  
  - quickSortMiddlePivot(...) // alternativa

2) Debe instrumentar métricas para graficar:  
  - comparisons (comparaciones)  
  - swaps (intercambios)  
  - recursiveCalls  
  - maxDepth

3) Debe ejecutar un benchmark reproducible:  
  - escenarios mínimos:  
    a) Ordenado  
    b) Inverso  
    c) Aleatorio (seed fijo)  
    d) Muchos repetidos (valores en rango pequeño)  
    e) Casi ordenado (opcional recomendado)  
  - tamaños n: varios (ej. 1000, 2000, 5000, 10000, 20000)

4) Debe imprimir CSV por consola en formato:  
  scenario,n,variant,comparisons,swaps,recursiveCalls,maxDepth  
  Donde variant ∈ {LAST\_PIVOT, MIDDLE\_PIVOT}

5) Debe validar que el arreglo quede ordenado (isSorted).

ENTREGABLES  
A) Archivo Java: QuickSortPivotComparison.java (o nombre similar)  
B) PDF con gráfica comparando ambos:  
  - Gráfica(s) de comparisons vs n por escenario  
  - Leyenda: LAST\_PIVOT vs MIDDLE\_PIVOT  
C) Archivo PROMPT.md con este texto exacto (y cualquier ajuste adicional)

SALIDA ESPERADA  
1) El contenido completo del .java listo para compilar y ejecutar.  
2) Instrucciones para compilar/ejecutar y generar results.csv.  
3) Un procedimiento simple para producir el PDF desde results.csv (Excel/Sheets o script local Python).

Comience generando el archivo Java completo.