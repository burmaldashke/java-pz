package semester1.practice13.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Task1StudentGradeBook {
    public static void main(String[] args) {
        String studentName = "Олександр Коваленко";
        StudentGradeBook book = new StudentGradeBook(studentName);

        book.setGrade("Java", 95);
        book.setGrade("Алгоритми", 82);
        book.setGrade("Вища математика", 54);
        book.setGrade("Бази даних", 89);
        book.setGrade("Фізика", 48);

        System.out.println("================ 🎓 ЕЛЕКТРОННИЙ ЖУРНАЛ СТУДЕНТА ================");
        System.out.println("Студент: " + studentName);
        if (!book.setGrade("Java", 120)) {
            System.out.println("  ⚠️ Відхилено некоректну оцінку: Java -> 120");
        }

        System.out.printf(Locale.US, "%n--- Стан до відсіву (%d предметів) ---%n",
                book.getGradesCopy().size());
        System.out.printf(Locale.US, "  • Середній бал:      %.2f%n", book.getAverageGrade());

        String bestSubject = book.getBestSubject();
        System.out.printf("  • Найкращий предмет: %s (%d)%n",
                bestSubject, book.getGrade(bestSubject));
        System.out.printf("  • Оцінка з \"Англійська\" (getOrDefault): %d%n",
                book.getGrade("Англійська"));

        List<String> failingSubjects = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : book.getGradesCopy().entrySet()) {
            if (entry.getValue() < 60) {
                failingSubjects.add(entry.getKey());
            }
        }
        Collections.sort(failingSubjects);

        System.out.println("\n--- Очищення нескладених предметів (< 60) через Iterator ---");
        int removed = book.removeFailingSubjects(60);
        System.out.printf("  🗑️ Видалено предметів: %d (%s)%n",
                removed, String.join(", ", failingSubjects));
        System.out.printf("  • Залишилось предметів: %d%n", book.getGradesCopy().size());
        System.out.printf(Locale.US, "  • Новий середній бал:   %.2f%n",
                book.getAverageGrade());

        HashMap<String, Integer> copy = book.getGradesCopy();
        copy.clear();

        System.out.println("\n--- Перевірка захисної копії ---");
        System.out.printf("  Розмір copy після clear(): %d | Розмір у журналі: %d ✅%n",
                copy.size(), book.getGradesCopy().size());
        System.out.println("================================================================");
    }
}

class StudentGradeBook {
    private final String studentName;
    private final HashMap<String, Integer> grades = new HashMap<>();

    public StudentGradeBook(String studentName) {
        this.studentName = studentName;
    }

    public boolean setGrade(String subject, int score) {
        if (subject == null || subject.trim().isEmpty() || score < 0 || score > 100) {
            return false;
        }
        grades.put(subject, score);
        return true;
    }

    public int getGrade(String subject) {
        return grades.getOrDefault(subject, 0);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        double total = 0;
        for (int grade : grades.values()) {
            total += grade;
        }
        return total / grades.size();
    }

    public String getBestSubject() {
        if (grades.isEmpty()) {
            return "Немає";
        }

        String bestSubject = "Немає";
        int bestGrade = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : grades.entrySet()) {
            if (entry.getValue() > bestGrade) {
                bestGrade = entry.getValue();
                bestSubject = entry.getKey();
            }
        }
        return bestSubject;
    }

    public int removeFailingSubjects(int minPassScore) {
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> iterator = grades.entrySet().iterator();

        while (iterator.hasNext()) {
            if (iterator.next().getValue() < minPassScore) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    public HashMap<String, Integer> getGradesCopy() {
        return new HashMap<>(grades);
    }
}