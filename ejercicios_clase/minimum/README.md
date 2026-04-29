# Minimum

Ejercicio corto de mínimo global por partición de datos.
`minimun.pfc` divide un vector de 4 enteros entre dos procesos y después combina los mínimos parciales.
Sirve como ejemplo simple de `cobegin/coend`.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/minimum/minimun.pfc ../ejercicios_clase/minimum/minimun.lis ../ejercicios_clase/minimum/minimun
./pint ../ejercicios_clase/minimum/minimun ../ejercicios_clase/minimum/minimun.pmd
```

`minimun.lis` deja el resultado de compilación y `minimun.pmd` los errores de ejecución si existen.
Si la compilación informa errores, editá `minimun.pfc` y repetí el ciclo de edición/compilación hasta resolverlos antes de ejecutar.

Después ingresá 4 enteros por entrada estándar.
