import os
import csv
import glob

def main():
    base_dir = "results"
    
    # Buscar todos los archivos resultados_resumen.csv en las subcarpetas
    pattern = os.path.join(base_dir, "*", "*", "resultados_resumen.csv")
    csv_files = glob.glob(pattern)

    if not csv_files:
        print("No se encontraron archivos resultados_resumen.csv en el directorio results.")
        return

    # Estructura principal para agrupar por experimento
    # experiments[nombre_experimento] = { "data": dict, "run_columns": set }
    experiments = {}

    for file in sorted(csv_files):
        # file format: results/experiment_X/run_Y/resultados_resumen.csv
        parts = file.split(os.sep)
        experiment_dir = parts[-3]
        run_dir = parts[-2]
        
        # Inicializar el experimento si no existe
        if experiment_dir not in experiments:
            experiments[experiment_dir] = {
                "data": {},
                "runs": set()
            }
        
        experiments[experiment_dir]["runs"].add(run_dir)

        with open(file, 'r', newline='') as f:
            reader = csv.DictReader(f)
            for row in reader:
                try:
                    workers = int(row['workers'])
                    runs = int(row['runs'])
                    average_ns = int(row['average_ns'])
                    min_ns = int(row['min_ns'])
                    max_ns = int(row['max_ns'])
                except (ValueError, KeyError):
                    continue # Saltar filas invalidas o mal formateadas
                
                key = (workers, runs)
                if key not in experiments[experiment_dir]["data"]:
                    experiments[experiment_dir]["data"][key] = {}
                
                experiments[experiment_dir]["data"][key][f"average_ns_{run_dir}"] = average_ns
                experiments[experiment_dir]["data"][key][f"min_ns_{run_dir}"] = min_ns
                experiments[experiment_dir]["data"][key][f"max_ns_{run_dir}"] = max_ns

    # Generar un archivo de salida por cada experimento
    for experiment_dir, exp_info in experiments.items():
        output_file = f"resumen_{experiment_dir}.csv"
        
        # Ordenar las columnas para que aparezcan en un orden consistente
        runs_sorted = sorted(list(exp_info["runs"]))
        run_columns = []
        for r in runs_sorted:
            run_columns.extend([f"average_ns_{r}", f"min_ns_{r}", f"max_ns_{r}"])
            
        data = exp_info["data"]

        with open(output_file, 'w', newline='') as f:
            fieldnames = ["workers", "runs"] + run_columns
            writer = csv.DictWriter(f, fieldnames=fieldnames)
            
            writer.writeheader()
            
            # Ordenar los datos por workers, luego por runs
            for key in sorted(data.keys()):
                row_dict = {"workers": key[0], "runs": key[1]}
                row_dict.update(data[key])
                writer.writerow(row_dict)

        print(f"Archivo generado exitosamente: {output_file}")

if __name__ == "__main__":
    main()
