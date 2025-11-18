package all;

import java.util.List;

public class BubbleSort implements Runnable {
    private List<Integer> array;
    private BarVisualizer visualizer;
    private volatile boolean isRunning = true;

    public BubbleSort(List<Integer> array, BarVisualizer visualizer) {
        this.array = array;
        this.visualizer = visualizer;
    }

    @Override
    public void run() {
        try {
            bubbleSort();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void bubbleSort() throws InterruptedException {
        int n = array.size();
        boolean swapped;

        for (int i = 0; i < n - 1 && isRunning; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1 && isRunning; j++) {
                updateVisualization(j, j + 1);
                Thread.sleep(500);

                if (array.get(j) > array.get(j + 1)) {
                    int temp = array.get(j);
                    array.set(j, array.get(j + 1));
                    array.set(j + 1, temp);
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

    private void updateVisualization(int index1, int index2) {
        javafx.application.Platform.runLater(() -> {
            visualizer.updateSortingField(array, index1, index2);
        });
    }

    public void stop() {
        isRunning = false;
    }
}