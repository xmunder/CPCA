# Paso de mensajes

Acá hay dos versiones del ejercicio de mínimo global con canales: `paso_de_mensajes_v1/` y `paso_de_mensajes_v2.pfc`.
La idea es repartir datos entre procesos y después reunir mínimos parciales por paso de mensajes.
Hay archivos `test.txt` ya listos y un `test.py` para regenerar entradas de prueba.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v2.pfc ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v2.lis ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v2
./pint ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v2 ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v2.pmd < ../ejercicios_clase/paso_de_mensajes/test.txt

./pfccomp ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v1/paso_de_mensajes.pfc ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v1/paso_de_mensajes.lis ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v1/paso_de_mensajes
./pint ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v1/paso_de_mensajes ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v1/paso_de_mensajes.pmd < ../ejercicios_clase/paso_de_mensajes/paso_de_mensajes_v1/test.txt
```

Cada `.lis` deja el resultado de compilación y cada `.pmd` los errores de ejecución si aparecen.
Si alguna compilación falla, corregí el `.pfc` correspondiente y repetí edición/compilación hasta no tener errores antes de ejecutar con `pint`.

Si querés regenerar `test.txt`, hacelo desde `ejercicios_clase/paso_de_mensajes/` con `python3 test.py`.
