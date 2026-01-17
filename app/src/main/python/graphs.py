import matplotlib.pyplot as plt
import os

BASE_DIR = None

def set_base_dir(path):
    global BASE_DIR
    BASE_DIR = path

def line_graph():
    x = [1, 2, 3, 4, 5]
    y = [10, 15, 25, 30, 40]

    plt.figure()
    plt.plot(x, y, marker='o')
    plt.title("Line Graph")

    file_path = os.path.join(BASE_DIR, "line.png")
    plt.savefig(file_path)
    plt.close()

    return file_path

def bar_chart():
    categories = ["A", "B", "C", "D"]
    values = [20, 35, 30, 10]

    plt.figure()
    plt.bar(categories, values)
    plt.title("Bar Chart")

    file_path = os.path.join(BASE_DIR, "bar.png")
    plt.savefig(file_path)
    plt.close()
    return file_path

def pie_chart():
    labels = ["Android", "iOS", "Web"]
    sizes = [50, 30, 20]

    plt.figure()
    plt.pie(sizes, labels=labels, autopct='%1.1f%%')
    plt.title("Pie Chart")

    file_path = os.path.join(BASE_DIR, "pie.png")
    plt.savefig(file_path)
    plt.close()
    return file_path

def scatter_plot():
    x = [5, 7, 8, 10, 12]
    y = [15, 20, 25, 30, 35]

    plt.figure()
    plt.scatter(x, y)
    plt.title("Scatter Plot")

    file_path = os.path.join(BASE_DIR, "scatter.png")
    plt.savefig(file_path)
    plt.close()
    return file_path

def histogram():
    data = [1, 2, 2, 3, 3, 3, 4, 4, 5]

    plt.figure()
    plt.hist(data, bins=5)
    plt.title("Histogram")

    file_path = os.path.join(BASE_DIR, "histogram.png")
    plt.savefig(file_path)
    plt.close()
    return file_path




