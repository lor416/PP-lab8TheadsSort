package all;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import java.io.IOException;
import java.util.List;

public class Controller {

    @FXML
    private Pane mainPane;

    private List<Integer> numbers;
    private BarVisualizer visualizer;
    private BubbleSort bubbleSort;

    @FXML
    public void initialize() {
        try {
            // Чтение чисел из файла
            numbers = Poloski.readFromFile("numbers.txt"); // укажите путь к вашему файлу

            // Инициализация визуализатора
            visualizer = new BarVisualizer(mainPane);

            // Отображение полосок
            visualizer.displayBars(numbers);

            // Запуск сортировки в отдельном потоке
            startSorting();

        } catch (IOException e) {
            e.printStackTrace();
            showError("Ошибка чтения файла");
        }
    }

    private void startSorting() {
        if (numbers == null || numbers.isEmpty()) {
            showError("Массив пуст");
            return;
        }

        // Создаем копию массива для сортировки
        List<Integer> numbersToSort = new java.util.ArrayList<>(numbers);

        // Инициализируем сортировку пузырьком
        bubbleSort = new BubbleSort(numbersToSort, visualizer);

        // Запускаем в отдельном потоке
        Thread sortThread = new Thread(bubbleSort);
        sortThread.setDaemon(true);
        sortThread.start();
    }

    private void showError(String message) {
        Label errorLabel = new Label(message);
        errorLabel.setLayoutX(50);
        errorLabel.setLayoutY(50);
        errorLabel.setStyle("-fx-text-fill: red; -fx-font-size: 16px;");
        mainPane.getChildren().add(errorLabel);
    }
}