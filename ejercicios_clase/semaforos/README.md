# Semáforos

Ejercicio de productor-consumidor con `buffer.pfc`.
Usa semáforos para coordinar buffer, índices y disponibilidad de datos/espacios.
El programa entra en ciclo infinito por diseño, así que se corta manualmente.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/semaforos/buffer.pfc ../ejercicios_clase/semaforos/buffer.lis ../ejercicios_clase/semaforos/buffer
./pint ../ejercicios_clase/semaforos/buffer ../ejercicios_clase/semaforos/buffer.pmd
```

`buffer.lis` contiene el resultado de compilación y `buffer.pmd` registra errores de ejecución si aparecen.
Si `buffer.lis` informa errores, editá `buffer.pfc` y recompilá hasta que no haya errores antes de volver a correr `pint`.

Si querés frenarlo, usá `Ctrl+C`.
