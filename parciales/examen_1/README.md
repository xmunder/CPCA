# Examen 1

Esta carpeta contiene la resolución en Pascal-FC de un criptograma concurrente.
La consigna y material de apoyo están en `CPCA_Examen1.pdf` y `criptogramas.pdf`.
El programa principal es `criptograma_concurrente.pfc`.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../parciales/examen_1/criptograma_concurrente.pfc ../parciales/examen_1/criptograma_concurrente.lis ../parciales/examen_1/criptograma_concurrente
./pint ../parciales/examen_1/criptograma_concurrente ../parciales/examen_1/criptograma_concurrente.pmd
```

`criptograma_concurrente.lis` contiene el resultado de compilación y `criptograma_concurrente.pmd` registra errores de ejecución si aparecen.
Si la compilación informa errores, editá `criptograma_concurrente.pfc` y repetí compilación/edición hasta que no haya errores antes de ejecutar con `pint`.

La entrada se carga por `stdin`: primero la cantidad de exploradores y después las tres palabras del criptograma, una por línea.
