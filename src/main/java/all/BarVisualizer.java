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
        if (numbers == null || numbers.isEmpty()) return;

        mainPane.getChildren().clear();
        int max = numbers.stream().map(Math::abs).max(Integer::compareTo).orElse(1);
        for (int field = 0; field < 3; field++) {
            createField(numbers, field, max);
        }
    }

    public void updateField(List<Integer> numbers, int fieldIndex) {
        if (numbers == null || numbers.isEmpty()) return;

        removeField(fieldIndex);
        int max = numbers.stream().map(Math::abs).max(Integer::compareTo).orElse(1);
        createField(numbers, fieldIndex, max);
    }

    // Создание поля
    private void createField(List<Integer> numbers, int field, int max) {
        double usableWidth = paneWidth - 40;
        double barWidth = (usableWidth / numbers.size()) - 5;
        double fieldHeight = paneHeight * 0.8 / 3;
        double fieldY = 20 + field * (fieldHeight + 20);

        for (int i = 0; i < numbers.size(); i++) {
            createBar(numbers.get(i), i, barWidth, fieldHeight, fieldY, max);
        }

        Label fieldLabel = new Label(getFieldTitle(field, numbers));
        fieldLabel.setLayoutX(10);
        fieldLabel.setLayoutY(fieldY);
        fieldLabel.setStyle("-fx-font-weight: bold;");
        mainPane.getChildren().add(fieldLabel);
    }

    // Создание столбца
    private void createBar(int number, int index, double barWidth,
                           double fieldHeight, double fieldY, int max) {
        boolean isNegative = number < 0;
        int absNumber = Math.abs(number);

        double percentage = (double) absNumber / max;
        double barHeight = percentage * (fieldHeight - 40);
        double x = 20 + index * (barWidth + 5);
        double y = fieldY + (fieldHeight - barHeight - 20);

        Rectangle rect = new Rectangle(x, y, barWidth, barHeight);
        rect.setFill(getColorForValue(absNumber, max));

        if (isNegative) {
            rect.setStroke(Color.BLACK);
            rect.setStrokeWidth(1);
        } else {
            rect.setStroke(null);
        }

        // Создание подписи
        Label label = new Label(String.valueOf(number));
        label.setLayoutX(x + barWidth/2 - 10);
        label.setLayoutY(y + barHeight + 5);

        mainPane.getChildren().addAll(rect, label);
    }

    // Удаление поля
    private void removeField(int fieldIndex) {
        mainPane.getChildren().removeIf(node -> {
            if (node instanceof Rectangle || node instanceof Label) {
                double layoutY = (node instanceof Rectangle) ? ((Rectangle) node).getY() :
                        (node instanceof Label) ? ((Label) node).getLayoutY() : 0;
                double fieldY = 20 + fieldIndex * ((paneHeight * 0.8 / 3) + 20);
                return layoutY >= fieldY && layoutY < fieldY + (paneHeight * 0.8 / 3);
            }
            return false;
        });
    }

    private String getFieldTitle(int field, List<Integer> numbers) {
        switch (field) {
            case 0: return "Сортировка пузырьком";
            case 1: return "Быстрая сортировка";
            case 2: return "Сортировка выбором";
            default: return "Поле " + (field + 1);
        }
    }

    private Color getColorForValue(int value, int max) {
        double ratio = (double) value  / (max);
        double hue = ratio * 300;
        return Color.hsb(hue, 0.8, 1.0);
    }
}