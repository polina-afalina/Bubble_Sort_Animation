package visualizer;

import javax.swing.*;

public class BubbleSortAnimator {
    // Перечисление для скоростей анимации с задержкой подсветки в миллисекундах
    public enum Speed {
        VERY_SLOW(1000), // Очень медленная скорость
        SLOW(500),       // Медленная скорость
        NORMAL(250),     // Нормальная скорость
        FAST(50),        // Быстрая скорость
        VERY_FAST(20);   // Очень быстрая скорость

        private final int highlightDelayMs;

        Speed(int delay) {
            this.highlightDelayMs = delay;
        }

        public int getHighlightDelay() {
            return highlightDelayMs;
        }
    }

    private final SortPanel panel;        // Панель для визуализации массива
    private Timer timer;                  // Таймер для анимации сортировки
    private int i = 0, j = 0;             // Индексы для прохода по массиву
    private boolean running = false;      // Флаг, идет ли сортировка
    private boolean paused = false;       // Флаг, на паузе ли сортировка
    private JButton startButton;          // Кнопка запуска сортировки
    private Speed speed = Speed.NORMAL;   // Текущая скорость анимации

    // Конструктор принимает панель визуализации
    public BubbleSortAnimator(SortPanel panel) {
        this.panel = panel;
    }

    // Устанавливаем скорость анимации
    public void setSpeed(Speed speed) {
        this.speed = speed;
    }

    // Проверка, идет ли сортировка
    public boolean isRunning() {
        return running;
    }

    // Проверка, на паузе ли сортировка
    public boolean isPaused() {
        return paused;
    }

    // Пауза сортировки
    public void pause() {
        paused = true;

        if (timer != null) {
            timer.stop();
        }
        panel.clearCompareIndices();
        panel.repaint();
    }


    // Продолжение сортировки
    public void resume() {
        paused = false;

        if (timer != null && running) {
            timer.start();
        }
    }

    // Стоп (сброс) сортировки
    public void stop() {

        running = false;
        paused = false;

        if (timer != null) {
            timer.stop();
        }

        panel.clearCompareIndices();
        panel.repaint();

        i = 0;
        j = 0;
    }

    // Метод запуска сортировки с передачей метки статуса и кнопки старта
    public void startSorting(JLabel statusLabel, JButton startButton) {
        if (running) return; // Если сортировка уже идет, не запускаем заново

        // Метка для отображения статуса сортировки
        this.startButton = startButton;
        running = true; // Устанавливаем флаг работы сортировки

        int[] array = panel.getArray(); // Получаем массив из панели
        i = 0;
        j = 0;

        timer = new Timer(10, null); // Создаем таймер с маленьким интервалом, действие будет добавлено позже

        timer.addActionListener(e -> {
            if (i < array.length - 1) {                       // Проходим по всему массиву
                if (j < array.length - i - 1) {               // Внутренний цикл сравнения соседних элементов
                    panel.setCompareIndices(j, j + 1);     // Подсвечиваем сравниваемые элементы
                    timer.stop();                             // Останавливаем таймер, чтобы показать подсветку

                    // Если текущий элемент больше следующего, меняем их местами
                    if (array[j] > array[j + 1]) {
                        int temp = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = temp;

                        // Подсвечиваем элемент после обмена с задержкой, затем продолжаем сортировку
                        panel.highlightIndex(j + 1, () -> {
                            j++;
                            panel.repaint();
                            if (running && !paused) timer.start(); // Запускаем таймер если сортировка продолжается
                        }, speed.getHighlightDelay());

                    } else {
                        // Если обмен не нужен, просто подсвечиваем элемент и продолжаем
                        panel.highlightIndex(j + 1, () -> {
                            j++;
                            panel.repaint();
                            if (running && !paused) timer.start();
                        }, speed.getHighlightDelay());
                    }
                } else {
                    // Когда внутренний цикл завершен, отмечаем часть массива как отсортированную
                    panel.markSorted(array.length - i - 1);
                    j = 0; // Сброс внутреннего счетчика
                    i++;   // Переход к следующему проходу
                }
            } else {
                // Когда весь массив отсортирован, отмечаем это и останавливаем сортировку
                panel.markSorted(0);
                panel.clearCompareIndices(); // Убираем подсветку
                statusLabel.setText("Сортировка завершена");

                // Меняем текст кнопки после завершения сортировки
                SwingUtilities.invokeLater(() -> {
                    startButton.setText("Начать сортировку");
                    startButton.setEnabled(true);
                });

                stopSorting();
            }
        });

        timer.setInitialDelay(0); // Без задержки перед первым срабатыванием
        timer.start();            // Запускаем таймер
    }

    // Остановка сортировки и таймера
    public void stopSorting() {
        if (timer != null) timer.stop();
        running = false;
        if (startButton != null) startButton.setEnabled(true); // Включаем кнопку запуска, если она есть
    }
}
