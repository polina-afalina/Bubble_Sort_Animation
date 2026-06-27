package visualizer;

import javax.swing.*;
import java.awt.*;

public class SortPanel extends JPanel {
    private int[] array;                 // Массив чисел для сортировки и отображения
    private int compareIndex1 = -1;      // Первый индекс сравниваемого элемента
    private int compareIndex2 = -1;      // Второй индекс сравниваемого элемента
    private int highlightIndex = -1;     // Индекс элемента для анимации подсветки
    private boolean pulse = false;       // Флаг, указывающий, что идет анимация подсветки
    private int sortedFrom = -1;         // Индекс, начиная с которого элементы считаются отсортированными

    // Конструктор: инициализируем массив и задаем предпочитаемый размер панели
    public SortPanel() {
        this.array = generateRandomArray(30);               // Создаем массив из 30 случайных чисел
        setPreferredSize(new Dimension(800, 600));  // Устанавливаем предпочтительный размер панели
    }

    // Создаем массив заданного размера с целыми числами от 0 до 500 включительно
    private int[] generateRandomArray(int size) {
        int[] arr = new int[size];                    // Создаем пустой массив
        for (int i = 0; i < size; i++) {
            arr[i] = 1+ (int)(Math.random() * 501);   // Заполняем случайным числом от 1 до 500
        }
        return arr;                                   // Возвращаем сгенерированный массив
    }

    // Генерируем новый массив и сбрасываем все индексы подсветки
    public void generateNewArray() {
        array = generateRandomArray(30);    // Создаем новый случайный массив
        sortedFrom = -1;                         // Сброс индекса отсортированных элементов
        compareIndex1 = -1;                      // Сброс первого индекса сравнения
        compareIndex2 = -1;                      // Сброс второго индекса сравнения
        highlightIndex = -1;                     // Сброс подсветки индекса
        repaint();                               // Перерисовываем панель
    }

    // Возвращаем текущий массив
    public int[] getArray() {
        return array;
    }

    // Устанавливаем индексы сравниваемых элементов (отображаются красным)
    public void setCompareIndices(int i, int j) {
        this.compareIndex1 = i;
        this.compareIndex2 = j;
        repaint();   // Перерисовываем панель, чтобы обновить цвета
    }

    // Очищаем индексы сравнения и подсветки
    public void clearCompareIndices() {
        this.compareIndex1 = -1;
        this.compareIndex2 = -1;
        this.highlightIndex = -1;
        repaint();   // Перерисовываем панель
    }

    // Подсвечиваем индекс, после задержки вызываем переданный Runnable
    public void highlightIndex(int index, Runnable after, int delayMs) {
        this.highlightIndex = index;    // Устанавливаем индекс подсветки
        this.pulse = true;              // Включаем анимацию
        repaint();                      // Перерисовываем панель

        // Таймер для выключения анимации и вызова действия после задержки
        Timer timer = new Timer(delayMs, e -> {
            pulse = false;    // Выключаем анимацию
            repaint();        // Перерисовываем панель
            after.run();      // Выполняем переданный код
        });
        timer.setRepeats(false);      // Таймер срабатывает один раз
        timer.start();                // Запускаем таймер
    }

    // Отмечаем, что элементы начиная с fromIndex отсортированы (отображаются черным)
    public void markSorted(int fromIndex) {
        this.sortedFrom = fromIndex;
        repaint();    // Обновляем отображение
    }

    // Метод отрисовки панели и столбиков с цветами и текстом
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        int padding = 10;                                             // Отступы от краев панели
        int panelWidth = getWidth() - 2 * padding;                    // Ширина доступной области с отступами
        int barWidth = panelWidth / array.length;                     // Ширина каждого столбика
        int offsetX = (getWidth() - (barWidth * array.length)) / 2;   // Центрируем столбики по горизонтали

        for (int i = 0; i < array.length; i++) {
            int height = array[i];                     // Высота столбика равна значению элемента массива
            int x = offsetX + i * barWidth;            // Позиция по X
            int y = getHeight() - height - padding;    // Позиция по Y снизу вверх

            // Выбираем цвет в зависимости от состояния элемента
            if (i == highlightIndex && pulse) {
                g.setColor(Color.GREEN);                             // Подсветка - зеленый
            } else if (i == compareIndex1 || i == compareIndex2) {
                g.setColor(Color.RED);                               // Сравниваемые элементы - красный
            } else if (sortedFrom != -1 && i >= sortedFrom) {
                g.setColor(Color.BLACK);                             // Отсортированные - черный
            } else {
                g.setColor(Color.GRAY);                              // Все остальные - серый
            }

            g.fillRect(x, y, barWidth - 2, height);    // Рисуем столбик

            g.setColor(Color.BLACK);                         // Цвет текста - черный

            String text = String.valueOf(array[i]);          // Значение для отображения
            int textWidth;

            // Если элемент подсвечен, увеличиваем шрифт и поднимаем текст выше
            if (i == highlightIndex && pulse) {
                Font baseFont = g.getFont();
                Font bigFont = baseFont.deriveFont(baseFont.getSize2D() * 2f);
                g.setFont(bigFont);
                textWidth = g.getFontMetrics().stringWidth(text);
                g.drawString(text, x + (barWidth - textWidth) / 2, y - 8);
                g.setFont(baseFont);    // Возвращаем базовый шрифт
            } else {
                Font baseFont = new Font("Arial", Font.PLAIN, 10);
                g.setFont(baseFont);
                textWidth = g.getFontMetrics().stringWidth(text);
                g.drawString(text, x + (barWidth - textWidth) / 2, y - 4);
            }
        }
    }

    // Проверяем, отсортирован ли массив
    public boolean isSorted() {
        for (int i = 1; i < array.length; i++) {
            if (array[i - 1] > array[i]) {
                return false;
            }
        }
        return true;
    }
}