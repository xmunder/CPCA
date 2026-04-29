#!/usr/bin/env bash

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
RESULTS_ROOT="${RESULTS_ROOT:-$ROOT_DIR/results}"
DATASET_MIN_EXPONENT="${DATASET_MIN_EXPONENT:-14}"
DATASET_MAX_EXPONENT="${DATASET_MAX_EXPONENT:-24}"
DATASET_EXPONENT_STEP="${DATASET_EXPONENT_STEP:-2}"
MAX_WORKERS_EXPONENT="${MAX_WORKERS_EXPONENT:-3}"
RUNS_PER_WORKER="${RUNS_PER_WORKER:-10}"
WARMUP_RUNS="${WARMUP_RUNS:-100}"
DEFAULT_PYTHON_BIN="$ROOT_DIR/.venv/bin/python"
PYTHON_BIN="${PYTHON_BIN:-$DEFAULT_PYTHON_BIN}"
SESSION_NAME="${SESSION_NAME:-experiment_$(date +%Y%m%d_%H%M%S)}"
SESSION_DIR="$RESULTS_ROOT/$SESSION_NAME"
OUT_DIR="$ROOT_DIR/out"

if (( DATASET_MIN_EXPONENT < 1 )); then
	printf 'DATASET_MIN_EXPONENT debe ser mayor o igual a 1\n' >&2
	exit 1
fi

if (( DATASET_MAX_EXPONENT < DATASET_MIN_EXPONENT )); then
	printf 'DATASET_MAX_EXPONENT debe ser mayor o igual a DATASET_MIN_EXPONENT\n' >&2
	exit 1
fi

if (( DATASET_EXPONENT_STEP < 1 )); then
	printf 'DATASET_EXPONENT_STEP debe ser mayor o igual a 1\n' >&2
	exit 1
fi

if (( MAX_WORKERS_EXPONENT < 1 )); then
	printf 'MAX_WORKERS_EXPONENT debe ser mayor o igual a 1\n' >&2
	exit 1
fi

if (( RUNS_PER_WORKER < 1 )); then
	printf 'RUNS_PER_WORKER debe ser mayor o igual a 1\n' >&2
	exit 1
fi

if [[ ! -x "$PYTHON_BIN" ]]; then
	printf 'No se encontró un intérprete Python ejecutable en %s\n' "$PYTHON_BIN" >&2
	printf 'Creá el entorno virtual en %s o exportá PYTHON_BIN con la ruta correcta.\n' "$DEFAULT_PYTHON_BIN" >&2
	exit 1
fi

mkdir -p "$SESSION_DIR" "$OUT_DIR"

printf 'Iniciando sesión %s\n' "$SESSION_NAME"
printf 'Resultados en %s\n' "$SESSION_DIR"
printf 'Compilando fuentes Java...\n'
javac -d "$OUT_DIR" "$ROOT_DIR"/src/lab/*.java

for exponent in $(seq "$DATASET_MIN_EXPONENT" "$DATASET_EXPONENT_STEP" "$DATASET_MAX_EXPONENT"); do
	TOTAL_NUMBERS=$((2**exponent))
	RUN_LABEL="run_2exp_${exponent}"
	RUN_DIR="$SESSION_DIR/$RUN_LABEL"
	DATA_FILE="$RUN_DIR/datos.bin"
	DETAILED_CSV="$RUN_DIR/resultados_detallados.csv"
	SUMMARY_CSV="$RUN_DIR/resultados_resumen.csv"
	PLOT_FILE="$RUN_DIR/resultados.png"
	LOG_FILE="$RUN_DIR/benchmark.log"

	mkdir -p "$RUN_DIR"

	printf '\n[%s] Generando datos con 2^%d = %d enteros...\n' "$RUN_LABEL" "$exponent" "$TOTAL_NUMBERS"
	java -cp "$OUT_DIR" lab.GenerateDataMain \
		--output "$DATA_FILE" \
		--count "$TOTAL_NUMBERS"

	printf '[%s] Ejecutando benchmark...\n' "$RUN_LABEL"
	java -cp "$OUT_DIR" lab.RunBenchmarkMain \
		--input "$DATA_FILE" \
		--detailed "$DETAILED_CSV" \
		--summary "$SUMMARY_CSV" \
		--max-exponent "$MAX_WORKERS_EXPONENT" \
		--runs "$RUNS_PER_WORKER" \
		--warmup "$WARMUP_RUNS" | tee "$LOG_FILE"

	printf '[%s] Generando gráfica...\n' "$RUN_LABEL"
	"$PYTHON_BIN" "$ROOT_DIR/scripts/plot_results.py" \
		--summary "$SUMMARY_CSV" \
		--output "$PLOT_FILE"
done

printf '\nSesión completada: %s\n' "$SESSION_DIR"
