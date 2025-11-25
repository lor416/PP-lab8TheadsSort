package all;

import javafx.fxml.FXML;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class Controller {

    @FXML
    private Pane mainPane;

    private List<Integer> numbers;
    private BarVisualizer visualizer;
    private BubbleSort[] sorters = new BubbleSort[3];

    @FXML
    public void initialize() {
        try {
            numbers = Poloski.readFromFile("numbers.txt");
            visualizer = new BarVisualizer(mainPane);
            visualizer.displayBars(numbers);
            startAllSorting();

        } catch (IOException e) {
            e.printStackTrace();
            showError("Ошибка чтения файла");
        }
    }

    private void startAllSorting() {
        if (numbers == null || numbers.isEmpty()) {
            showError("Массив пуст");
            return;
        }

        // Запускаем все три сортировки в отдельных потоках
        for (int i = 0; i < 3; i++) {
            List<Integer> numbersCopy = new ArrayList<>(numbers);
            sorters[i] = new BubbleSort(numbersCopy, visualizer, i);
            Thread sortThread = new Thread(sorters[i]);
            sortThread.setDaemon(true);
            sortThread.start();
        }
    }

    private void showError(String message) {
        Label errorLabel = new Label(message);
        errorLabel.setLayoutX(50);
        errorLabel.setLayoutY(50);
        errorLabel.setStyle("-fx-text-fill: red; -fx-font-size: 16px;");
        mainPane.getChildren().add(errorLabel);
    }
}