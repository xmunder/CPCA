# Buffer con monitor

Este ejemplo resuelve el buffer productor-consumidor usando `monitor` y condiciones.
`buffer.pfc` encapsula las operaciones `put` y `get` en vez de manejar semáforos a mano.
La ejecución es finita: productor y consumidor hacen 100 operaciones cada uno.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/buffer_monitor/buffer.pfc ../ejercicios_clase/buffer_monitor/buffer.lis ../ejercicios_clase/buffer_monitor/buffer
./pint ../ejercicios_clase/buffer_monitor/buffer ../ejercicios_clase/buffer_monitor/buffer.pmd
```

`buffer.lis` contiene el resultado de compilación y `buffer.pmd` guarda errores de ejecución si aparecen.
Si el compilador reporta errores, editá `buffer.pfc` y recompilá hasta que no haya errores antes de correr `pint`.

Puede terminar sin mostrar mucho en pantalla, porque el ejemplo casi no imprime salida.
