# Laboratorio 5b

Este laboratorio quedó separado en responsabilidades claras:

- `cmd/generate-data`: genera el archivo binario con enteros `int32` aleatorios.
- `cmd/run-benchmark`: calcula el mínimo global con goroutines y paso de mensajes.
- `scripts/run_experiments.sh`: orquesta múltiples corridas y guarda resultados por sesión.
- `scripts/plot_results.py`: genera la imagen del benchmark para una corrida concreta.

## Ejecutar una sesión completa

```bash
chmod +x scripts/run_experiments.sh
./scripts/run_experiments.sh
```

## Variables opcionales del script

```bash
DATASET_MIN_EXPONENT=14 \
DATASET_MAX_EXPONENT=24 \
DATASET_EXPONENT_STEP=2 \
MAX_WORKERS_EXPONENT=14 \
RUNS_PER_WORKER=10 \
PYTHON_BIN=/ruta/al/python/del/venv \
./scripts/run_experiments.sh
```

Por defecto el script usa:

```bash
.venv/bin/python
```

Si no existe o querés usar otro entorno virtual, exportá `PYTHON_BIN` explícitamente.

Cada run de la sesión genera un dataset distinto usando potencias de 2 en el rango `2^DATASET_MIN_EXPONENT` hasta `2^DATASET_MAX_EXPONENT`, avanzando según `DATASET_EXPONENT_STEP`.

Los resultados se guardan en `results/<session>/run_2exp_<n>/` con:

- `datos.bin`
- `resultados_detallados.csv`
- `resultados_resumen.csv`
- `resultados.png`
- `benchmark.log`
