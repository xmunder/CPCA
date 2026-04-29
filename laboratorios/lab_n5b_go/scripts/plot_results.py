import argparse
from pathlib import Path

import matplotlib.pyplot as plt
import pandas as pd
import seaborn as sns


def build_chart(summary_path: Path, output_path: Path) -> None:
    df = pd.read_csv(summary_path)

    sns.set_theme(style="whitegrid", context="talk", palette="deep")
    fig, ax = plt.subplots(figsize=(12, 7))

    sns.lineplot(
        data=df,
        x="workers",
        y="average_ns",
        marker="o",
        linewidth=2.5,
        markersize=8,
        ax=ax,
    )

    ax.set_xscale("log", base=2)
    # ax.set_title(
    #     "Tiempo promedio de ejecución según cantidad de goroutines",
    #     pad=15,
    #     weight="bold",
    # )
    ax.set_xlabel("Cantidad de goroutines")
    ax.set_ylabel("Tiempo promedio (ns)")
    ax.grid(True, which="both", linestyle="--", alpha=0.35)

    output_path.parent.mkdir(parents=True, exist_ok=True)
    fig.tight_layout()
    fig.savefig(output_path, dpi=300, bbox_inches="tight")
    plt.close(fig)


def parse_args() -> argparse.Namespace:
    parser = argparse.ArgumentParser(
        description="Genera una gráfica PNG a partir del CSV resumen del benchmark"
    )
    parser.add_argument("--summary", required=True, help="ruta al CSV resumen")
    parser.add_argument(
        "--output", required=True, help="ruta de la imagen PNG a generar"
    )
    return parser.parse_args()


def main() -> None:
    args = parse_args()
    build_chart(Path(args.summary), Path(args.output))


if __name__ == "__main__":
    main()
