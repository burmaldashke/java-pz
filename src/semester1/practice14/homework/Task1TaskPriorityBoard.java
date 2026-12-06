package semester1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;

enum Priority {
    LOW, MEDIUM, HIGH, CRITICAL
}

public class Task1TaskPriorityBoard {

    private final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public void addTask(Priority priority, String task) {
        ArrayList<String> tasks = board.getOrDefault(priority, new ArrayList<>());
        tasks.add(task);
        board.put(priority, tasks);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    public void printBoard() {
        int total = 0;
        for (Priority priority : Priority.values()) {
            ArrayList<String> tasks = board.getOrDefault(priority, new ArrayList<>());
            int count = getTasksCount(priority);
            total += count;
            System.out.printf("  [%-8s] (%d шт.): %s%n", priority, count, tasks);
        }
        System.out.println("  Загальна кількість задач на дошці: " + total);
    }

    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int removedCount = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    removedCount++;
                    System.out.printf("  [%-8s] Видалено: %s%n", entry.getKey(), task);
                }
            }
        }
        return removedCount;
    }

    public static void main(String[] args) {
        Task1TaskPriorityBoard taskBoard = new Task1TaskPriorityBoard();

        taskBoard.addTask(Priority.LOW, "Оновити README проєкту");
        taskBoard.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        taskBoard.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        taskBoard.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        taskBoard.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        taskBoard.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        taskBoard.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        taskBoard.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("=== 1. ПОЧАТКОВИЙ СТАН ДОШКИ ===");
        taskBoard.printBoard();

        System.out.println("\n=== 2. ПЕРЕВІРКА NULL-КЛЮЧА В ENUMMAP ===");
        try {
            taskBoard.board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("  Перехоплено NullPointerException: EnumMap не підтримує null-ключі через виклик ordinal().");
        }

        System.out.println("\n=== 3. ОЧИЩЕННЯ ВИКОНАНИХ ЗАДАЧ ([DONE]) ===");
        int removed = removeCompletedTasks(taskBoard.board);
        System.out.println("  Всього видалено задач: " + removed);

        System.out.println("\n=== 4. СТАН ДОШКИ ПІСЛЯ ОЧИЩЕННЯ ===");
        taskBoard.printBoard();
    }
}