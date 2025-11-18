package all;

import javafx.scene.layout.Pane;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import java.util.List;

public class BarVisualizer {
    private Pane mainPane;
    private double paneWidth = 1087.0;
    private double paneHeight = 697.0;

    public BarVisualizer(Pane mainPane) {
        this.mainPane = mainPane;
    }

    public void displayBars(List<Integer> numbers) {
        displayBars(numbers, -1, -1); // Без выделения
    }

    public void displayBars(List<Integer> numbers, int highlightIndex1, int highlightIndex2) {
        if (numbers == null || numbers.isEmpty()) {
            return;
        }

        mainPane.getChildren().clear();
        int max = numbers.stream().max(Integer::compareTo).orElse(1);
        int min = numbers.stream().min(Integer::compareTo).orElse(0);
        double usableWidth = paneWidth - 40;
        double barWidth = (usableWidth / numbers.size()) - 5;

        double maxHeight = paneHeight * 0.8;

        //  три одинаковых поля
        double fieldHeight = maxHeight / 3;

        for (int field = 0; field < 3; field++) {
            double fieldY = 20 + field * (fieldHeight + 20);

            for (int i = 0; i < numbers.size(); i++) {
                int number = numbers.get(i);

                // высота
                double percentage = (double) number / max;
                double barHeight = percentage * (fieldHeight - 40);

                double x = 20 + i * (barWidth + 5);
                double y = fieldY + (fieldHeight - barHeight - 20);

                Rectangle rect = new Rectangle(x, y, barWidth, barHeight);

                rect.setFill(getColorForValue(number, min, max));

                rect.setStroke(Color.BLACK);

                Label label = new Label(String.valueOf(number));
                label.setLayoutX(x + barWidth/2 - 10);
                label.setLayoutY(y + barHeight + 5);

                mainPane.getChildren().addAll(rect, label);
            }

            Label fieldLabel = new Label(getFieldTitle(field, numbers));
            fieldLabel.setLayoutX(10);
            fieldLabel.setLayoutY(fieldY);
            fieldLabel.setStyle("-fx-font-weight: bold;");
            mainPane.getChildren().add(fieldLabel);
        }
    }

    private String getFieldTitle(int field, List<Integer> numbers) {
        switch (field) {
            case 0: return "Сортировка пузырьком";
            case 1: return "массив 2";
            case 2: return "массив 3";
            default: return "Поле " + (field + 1);
        }
    }

    private Color getColorForValue(int value, int min, int max) {
        double ratio = (double) (value - min) / (max - min);
        double hue = ratio * 300; // Полный круг цветов
        return Color.hsb(hue, 0.8, 1.0);
    }

    // Метод для обновления только первого поля
    public void updateSortingField(List<Integer> numbers, int highlightIndex1, int highlightIndex2) {
        if (numbers == null || numbers.isEmpty()) {
            return;
        }

        // Удаляем только элементы первого поля и перерисовываем его
        mainPane.getChildren().removeIf(node -> {
            if (node instanceof Rectangle || node instanceof Label) {
                double layoutY = (node instanceof Rectangle) ? ((Rectangle) node).getY() :
                        (node instanceof Label) ? ((Label) node).getLayoutY() : 0;
                return layoutY < paneHeight * 0.35; // Удаляем только первый блок
            }
            return false;
        });

        int max = numbers.stream().max(Integer::compareTo).orElse(1);
        int min = numbers.stream().min(Integer::compareTo).orElse(0);

        double usableWidth = paneWidth - 40;
        double barWidth = (usableWidth / numbers.size()) - 5;

        double fieldHeight = paneHeight * 0.8 / 3;
        double fieldY = 20;

        for (int i = 0; i < numbers.size(); i++) {
            int number = numbers.get(i);

            double percentage = (double) number / max;
            double barHeight = percentage * (fieldHeight - 40);
            double x = 20 + i * (barWidth + 5);
            double y = fieldY + (fieldHeight - barHeight - 20);
            Rectangle rect = new Rectangle(x, y, barWidth, barHeight);

            rect.setFill(getColorForValue(number, min, max));
            rect.setStroke(Color.BLACK);

            // подпись
            Label label = new Label(String.valueOf(number));
            label.setLayoutX(x + barWidth/2 - 10);
            label.setLayoutY(y + barHeight + 5);

            mainPane.getChildren().addAll(rect, label);
        }
    }
}