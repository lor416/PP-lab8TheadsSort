package all;

import java.util.List;

public class BubbleSort implements Runnable {
    private List<Integer> array;
    private BarVisualizer visualizer;
    private volatile boolean isRunning = true;
    private int fieldIndex; // Индекс поля (0, 1, 2)

    public BubbleSort(List<Integer> array, BarVisualizer visualizer, int fieldIndex) {
        this.array = array;
        this.visualizer = visualizer;
        this.fieldIndex = fieldIndex;
    }

    @Override
    public void run() {
        try {
            switch (fieldIndex) {
                case 0: bubbleSort(); break;
                case 1: quickSort(0, array.size() - 1); break;
                case 2: selectionSort(); break;
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Сортировка пузырьком для поля 0
    private void bubbleSort() throws InterruptedException {
        int n = array.size();
        boolean swapped;

        for (int i = 0; i < n - 1 && isRunning; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1 && isRunning; j++) {
                updateVisualization(j, j + 1);
                Thread.sleep(50);

                if (array.get(j) > array.get(j + 1)) {
                    swap(j, j + 1);
                    swapped = true;
                    updateVisualization(j, j + 1);
                }
            }
            if (!swapped) break;
        }
        if (isRunning) {
            updateVisualization(-1, -1);
        }
    }

    // Быстрая сортировка для поля 1
    private void quickSort(int low, int high) throws InterruptedException {
        if (low < high && isRunning) {
            int pi = partition(low, high);
            Thread.sleep(50);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) throws InterruptedException {
        int pivot = array.get(high);
        int i = (low - 1);

        for (int j = low; j < high && isRunning; j++) {
            updateVisualization(j, high);
            Thread.sleep(50);

            if (array.get(j) <= pivot) {
                i++;
                swap(i, j);
                updateVisualization(i, j);
            }
        }
        swap(i + 1, high);
        updateVisualization(i + 1, high);
        return i + 1;
    }

    // Сортировка выбором для поля 2
    private void selectionSort() throws InterruptedException {
        int n = array.size();

        for (int i = 0; i < n - 1 && isRunning; i++) {
            int minIdx = i;

            for (int j = i + 1; j < n && isRunning; j++) {
                updateVisualization(minIdx, j);
                Thread.sleep(50);

                if (array.get(j) < array.get(minIdx)) {
                    minIdx = j;
                    updateVisualization(minIdx, j);
                }
            }
            swap(i, minIdx);
            updateVisualization(i, minIdx);
        }
        if (isRunning) {
            updateVisualization(-1, -1);
        }
    }

    private void swap(int i, int j) {
        int temp = array.get(i);
        array.set(i, array.get(j));
        array.set(j, temp);
    }

    private void updateVisualization(int index1, int index2) {
        javafx.application.Platform.runLater(() -> {
            visualizer.updateField(array, fieldIndex);
        });
    }

    public void stop() {
        isRunning = false;
    }
}