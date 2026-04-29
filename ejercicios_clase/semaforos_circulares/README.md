# Semáforos con buffer circular

Versión de productor-consumidor con buffer circular en `buffer.pfc`.
Trabaja con `mutex`, `notfull` y `notempty`, y además muestra los valores consumidos.
También queda ejecutándose indefinidamente porque productor y consumidor repiten para siempre.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/semaforos_circulares/buffer.pfc ../ejercicios_clase/semaforos_circulares/buffer.lis ../ejercicios_clase/semaforos_circulares/buffer
./pint ../ejercicios_clase/semaforos_circulares/buffer ../ejercicios_clase/semaforos_circulares/buffer.pmd
```

`buffer.lis` guarda el resultado de compilación y `buffer.pmd` los errores de ejecución si existen.
Si la compilación falla, corregí `buffer.pfc` y repetí edición/compilación hasta no tener errores antes de ejecutar otra vez.

Cortalo con `Ctrl+C` cuando quieras terminar la prueba.
