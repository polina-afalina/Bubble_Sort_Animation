package visualizer;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private final SortPanel sortPanel;
    private final JButton startButton;
    private final JButton stopButton;
    private final JLabel statusLabel;
    private final BubbleSortAnimator animator;
    private final JComboBox<String> speedSelector;

    public MainWindow() {
        /*-- Отображение окна --*/
        setTitle("Визуализация работы алгоритма сортировки методом простого обмена (пузырьком)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        /*-- Элементы панели управления --*/
        sortPanel = new SortPanel();
        animator = new BubbleSortAnimator(sortPanel);

        startButton = new JButton("Начать сортировку");
        stopButton = new JButton("Стоп");
        stopButton.setEnabled(false);
        statusLabel = new JLabel("Нажмите кнопку для начала сортировки", SwingConstants.CENTER);

        speedSelector = new JComboBox<>(new String[]{"Очень медленно","Медленно", "Нормально", "Быстро", "Очень быстро"});
        speedSelector.setSelectedIndex(1);
        setLayout(new BorderLayout());
        add(sortPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel controlsPanel = new JPanel();
        controlsPanel.add(new JLabel("Скорость:"));
        controlsPanel.add(speedSelector);
        controlsPanel.add(startButton);
        controlsPanel.add(stopButton);

        bottomPanel.add(controlsPanel, BorderLayout.WEST);
        bottomPanel.add(statusLabel, BorderLayout.CENTER);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(bottomPanel, BorderLayout.SOUTH);

        /*-- Обработчики событий --*/
        // Клик по кнопке "Начать"
        startButton.addActionListener(e -> {

            if (!animator.isRunning()) {

                // запуск новой сортировки
                statusLabel.setText("Идет сортировка...");

                animator.setSpeed(getSelectedSpeed());
                animator.startSorting(statusLabel, startButton);

                startButton.setText("Приостановить сортировку");
                stopButton.setEnabled(true);

            } else if (!animator.isPaused()) {

                // пауза
                animator.pause();

                startButton.setText("Продолжить сортировку");
                statusLabel.setText("Сортировка приостановлена");


            } else {

                // продолжить
                animator.resume();

                startButton.setText("Приостановить сортировку");
                statusLabel.setText("Идет сортировка...");
            }

        });

        // Клик по кнопке "Стоп"
        stopButton.addActionListener(e -> {

            animator.stop();

            sortPanel.generateNewArray();

            startButton.setText("Начать сортировку");
            stopButton.setEnabled(false);

            statusLabel.setText("Сортировка сброшена");

        });

        // Клик по опции в пикере скоростей анимации
        speedSelector.addActionListener(e -> {
            if (animator.isRunning()) {
                animator.setSpeed(getSelectedSpeed());
            }
        });
    }

    /*-- Методы --*/
    // Выбор опции в пикере скоростей
    private BubbleSortAnimator.Speed getSelectedSpeed() {
        return switch (speedSelector.getSelectedIndex()) {
            case 0 -> BubbleSortAnimator.Speed.VERY_SLOW;
            case 1 -> BubbleSortAnimator.Speed.SLOW;
            case 2 -> BubbleSortAnimator.Speed.NORMAL;
            case 3 -> BubbleSortAnimator.Speed.FAST;
            case 4 -> BubbleSortAnimator.Speed.VERY_FAST;
            default -> BubbleSortAnimator.Speed.NORMAL;
        };
    }

    /*-- Функция main для запуска программы --*/
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
}
