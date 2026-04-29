# Ejercicios de clase

Esta carpeta reúne ejemplos cortos de concurrencia en Pascal-FC.
Acá aparecen semáforos, monitores, paso de mensajes y partición de datos.
Varios ejercicios están pensados para mirar la sincronización más que para tener una salida “linda”.

## Cómo ejecutarlo

Todos dependen del compilador que ahora está en `pascal_fc/`.
Desde la raíz del repo podés correr, por ejemplo:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/semaforos/buffer.pfc ../ejercicios_clase/semaforos/buffer.lis ../ejercicios_clase/semaforos/buffer
./pint ../ejercicios_clase/semaforos/buffer ../ejercicios_clase/semaforos/buffer.pmd
```

`buffer.lis` guarda el resultado de compilación y `buffer.pmd` los errores de ejecución si existen.
Si la compilación falla, editá el fuente y repetí compilación/edición hasta que no haya errores antes de ejecutar con `pint`.

Si el programa queda corriendo indefinidamente, es esperable en varios ejemplos de productor-consumidor.
