# Laboratorio 2

Acá están los ejercicios de partición de datos en Pascal-FC.
`Lab_no2a` calcula mínimo global, `Lab_no2b` hace producto punto y `Lab_no2c` ordena y mergea partes del vector.
Cada subcarpeta ya trae un `data.txt` para probar el programa.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../laboratorios/lab_n2/Lab_no2a/lab02a.pfc ../laboratorios/lab_n2/Lab_no2a/lab02a.lis ../laboratorios/lab_n2/Lab_no2a/lab02a
./pint ../laboratorios/lab_n2/Lab_no2a/lab02a ../laboratorios/lab_n2/Lab_no2a/lab02a.pmd < ../laboratorios/lab_n2/Lab_no2a/data.txt

./pfccomp ../laboratorios/lab_n2/Lab_no2b/lab02b.pfc ../laboratorios/lab_n2/Lab_no2b/lab02b.lis ../laboratorios/lab_n2/Lab_no2b/lab02b
./pint ../laboratorios/lab_n2/Lab_no2b/lab02b ../laboratorios/lab_n2/Lab_no2b/lab02b.pmd < ../laboratorios/lab_n2/Lab_no2b/data.txt

./pfccomp ../laboratorios/lab_n2/Lab_no2c/lab02c.pfc ../laboratorios/lab_n2/Lab_no2c/lab02c.lis ../laboratorios/lab_n2/Lab_no2c/lab02c
./pint ../laboratorios/lab_n2/Lab_no2c/lab02c ../laboratorios/lab_n2/Lab_no2c/lab02c.pmd < ../laboratorios/lab_n2/Lab_no2c/data.txt
```

Cada `.lis` deja el resultado de compilación y cada `.pmd` los errores de ejecución si aparecen.
Si alguna compilación falla, corregí el `.pfc` y repetí el ciclo de edición/compilación hasta no tener errores antes de ejecutar con `pint`.
