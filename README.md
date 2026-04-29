# CPCA — Concurrencia, Paralelismo y Computación de Alto desempeño 

Proyecto académico para estudiar concurrencia de forma práctica.
Acá hay ejercicios de clase, laboratorios y material de parcial usando Pascal-FC, Java y Go.
El foco está en comparar mecanismos y modelos de ejecución, no solo en “hacer que corra”.

## Conceptos que se trabajan

- concurrencia y sincronización
- secciones críticas y exclusión mutua
- semáforos
- monitores y variables de condición
- paso de mensajes con canales
- partición de datos y reducción paralela
- benchmarks y comparativas entre implementaciones

## Lenguajes usados

- **Pascal-FC** para ejercicios y laboratorios de concurrencia clásica
- **Java** para comparativas con threads y memoria compartida
- **Go** para comparativas con goroutines y canales

## Estructura del repo

```text
pascal_fc/                      compilador Pascal-FC usado en la materia
ejercicios_clase/              ejercicios cortos de concurrencia en Pascal-FC
laboratorios/
  lab_n1/                      introducción y ejercicios básicos
  lab_n2/                      partición de datos en Pascal-FC
  lab_n5b_go/                  benchmark de mínimo global en Go
  lab_n5b_java/                benchmark equivalente en Java
parciales/
  examen_1/                    material y resolución del primer parcial
skills/                        material auxiliar para agentes locales
```

## Cómo usar Pascal-FC desde `pascal_fc/`

Requisito: tener `fpc` (Free Pascal Compiler) instalado.

Desde la raíz del repo:

```bash
cd pascal_fc
make all

./pfccomp helloworld.pas helloworld.lis helloworld
./pint helloworld helloworld.pmd
```

Para un programa del repo, usando rutas relativas reales:

```bash
cd pascal_fc

./pfccomp ../ejercicios_clase/semaforos/buffer.pfc ../ejercicios_clase/semaforos/buffer.lis ../ejercicios_clase/semaforos/buffer
./pint ../ejercicios_clase/semaforos/buffer ../ejercicios_clase/semaforos/buffer.pmd
```

- El archivo `.lis` contiene el resultado/listado de compilación.
- El archivo `.pmd` contiene errores de ejecución si existen.
- Si la compilación informa errores, editá el `.pfc`, recompilá y repetí ese ciclo hasta que no haya errores antes de volver a ejecutar con `pint`.

Para programas que leen entrada estándar, la redirección va en la ejecución:

```bash
cd pascal_fc

./pfccomp ../laboratorios/lab_n2/Lab_no2a/lab02a.pfc ../laboratorios/lab_n2/Lab_no2a/lab02a.lis ../laboratorios/lab_n2/Lab_no2a/lab02a
./pint ../laboratorios/lab_n2/Lab_no2a/lab02a ../laboratorios/lab_n2/Lab_no2a/lab02a.pmd < ../laboratorios/lab_n2/Lab_no2a/data.txt
```

## Créditos

La base del compilador incluida en `pascal_fc/` proviene del repositorio original de Pascal-FC:

- https://github.com/lexbailey/Pascal-FC

En este trabajo quedó incorporada y adaptada como parte de un proyecto académico para estudiar concurrencia con Pascal-FC, Java y Go.
El `README.md` dentro de `pascal_fc/` mantiene el contexto original del compilador y ajusta las instrucciones al flujo real con `pfccomp` y `pint`.
