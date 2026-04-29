# Laboratorio 1

Este bloque junta tres trabajos en Pascal-FC: un introductorio, un cálculo de vuelos y un producto punto.
Los archivos principales son `Lab_no1_introductory/prueba.pfc`, `Lab_no1a/lab01a.pfc` y `Lab_no1b/lab01b.pfc`.
Los dos últimos piden datos por teclado.

## Cómo ejecutarlo

Desde la raíz del repo:

```bash
cd pascal_fc

./pfccomp ../laboratorios/lab_n1/Lab_no1_introductory/prueba.pfc ../laboratorios/lab_n1/Lab_no1_introductory/prueba.lis ../laboratorios/lab_n1/Lab_no1_introductory/prueba
./pint ../laboratorios/lab_n1/Lab_no1_introductory/prueba ../laboratorios/lab_n1/Lab_no1_introductory/prueba.pmd

./pfccomp ../laboratorios/lab_n1/Lab_no1a/lab01a.pfc ../laboratorios/lab_n1/Lab_no1a/lab01a.lis ../laboratorios/lab_n1/Lab_no1a/lab01a
./pint ../laboratorios/lab_n1/Lab_no1a/lab01a ../laboratorios/lab_n1/Lab_no1a/lab01a.pmd

./pfccomp ../laboratorios/lab_n1/Lab_no1b/lab01b.pfc ../laboratorios/lab_n1/Lab_no1b/lab01b.lis ../laboratorios/lab_n1/Lab_no1b/lab01b
./pint ../laboratorios/lab_n1/Lab_no1b/lab01b ../laboratorios/lab_n1/Lab_no1b/lab01b.pmd
```

Cada archivo `.lis` contiene el resultado de compilación y cada `.pmd` los errores de ejecución si existen.
Si alguna compilación marca errores, editá el `.pfc` correspondiente y recompilá hasta que no haya errores antes de ejecutar.

`lab01a` y `lab01b` piden datos por entrada estándar cuando arrancan.
