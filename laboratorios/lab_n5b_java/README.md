# Laboratorio 5b en Java

Esta versión replica el laboratorio de Go, pero usando **Java + Threads**.

## Responsabilidades

- `lab.GenerateDataMain`: genera el archivo binario con enteros `int32` aleatorios.
- `lab.RunBenchmarkMain`: calcula el mínimo global usando threads y memoria compartida.
- `scripts/run_experiments.sh`: compila, genera datos, ejecuta benchmark y arma resultados.
- `scripts/plot_results.py`: genera la gráfica PNG a partir del CSV resumen.

## Requisitos que cumple

- Archivo con `2^14` enteros `int32` aleatorios.
- Benchmark con `1, 2, 4, ..., 2^13` threads.
- Tiempo medido con `System.nanoTime()`.
- Al menos `10` repeticiones por cantidad de threads.
- CSV detallado, CSV resumen y gráfica.

## Ejecutar una sesión completa

```bash
chmod +x scripts/run_experiments.sh
./scripts/run_experiments.sh
```

## Variables opcionales

```bash
DATASET_MIN_EXPONENT=14 \
DATASET_MAX_EXPONENT=24 \
DATASET_EXPONENT_STEP=2 \
MAX_WORKERS_EXPONENT=13 \
RUNS_PER_WORKER=10 \
PYTHON_BIN=/ruta/al/python/del/venv \
./scripts/run_experiments.sh
```

Por defecto el script usa:

```bash
.venv/bin/python
```

Si no existe o querés usar otro entorno virtual, exportá `PYTHON_BIN` explícitamente.

## Estructura de salida

Cada sesión genera múltiples runs dentro de la misma sesión, por ejemplo `2^14`, `2^16`, ..., `2^24` si usás la configuración por defecto:

```text
results/<session>/
├── run_2exp_14/
│   ├── benchmark.log
│   ├── datos.bin
│   ├── resultados_detallados.csv
│   ├── resultados_resumen.csv
│   └── resultados.png
├── run_2exp_16/
├── run_2exp_18/
├── run_2exp_20/
├── run_2exp_22/
└── run_2exp_24/
```

## Ejecución manual

```bash
javac -d out src/lab/*.java

java -cp out lab.GenerateDataMain --output datos.bin --count 16384

java -cp out lab.RunBenchmarkMain \
  --input datos.bin \
  --detailed resultados_detallados.csv \
  --summary resultados_resumen.csv \
  --max-exponent 13 \
  --runs 10

python3 scripts/plot_results.py \
  --summary resultados_resumen.csv \
  --output resultados.png
```
