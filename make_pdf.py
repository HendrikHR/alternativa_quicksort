import csv
from collections import defaultdict
import matplotlib.pyplot as plt
from matplotlib.backends.backend_pdf import PdfPages

CSV_FILE = "results.csv"
OUT_PDF = "quicksort_compare.pdf"

# data[scenario][variant] -> list of (n, comparisons)
data = defaultdict(lambda: defaultdict(list))

with open(CSV_FILE, newline="", encoding="utf-8") as f:
    reader = csv.DictReader(f)
    for row in reader:
        scenario = row["scenario"]
        n = int(row["n"])
        variant = row["variant"]
        comparisons = int(row["comparisons"])
        data[scenario][variant].append((n, comparisons))

# ordenar por n
for sc in data:
    for v in data[sc]:
        data[sc][v].sort(key=lambda x: x[0])

with PdfPages(OUT_PDF) as pdf:
    for scenario in data:
        plt.figure()
        for variant in sorted(data[scenario].keys()):
            xs = [n for n, c in data[scenario][variant]]
            ys = [c for n, c in data[scenario][variant]]
            plt.plot(xs, ys, marker="o", label=variant)

        plt.title(f"QuickSort: LAST vs MIDDLE (Comparaciones) - {scenario}")
        plt.xlabel("n (tamaño del arreglo)")
        plt.ylabel("Comparaciones")
        plt.legend()
        plt.grid(True, linestyle="--", linewidth=0.5)
        pdf.savefig()
        plt.close()

print(f"PDF generado: {OUT_PDF}")