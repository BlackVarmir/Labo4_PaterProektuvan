import java.util.*;
import java.util.stream.*;

/**
 * Лабораторна робота №4 — Лямбда вирази та Stream API
 *
 * Кожне з 13 завдань — окремий статичний метод, який отримує дані як параметри
 * і повертає результат. Демонстрація викликів — у методі main().
 */
public class Main {

    // ============================================================
    // 1. Відфільтрувати непарні числа зі списку цілих чисел
    // ============================================================
    public static List<Integer> filterOddNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 != 0)
                .collect(Collectors.toList());
    }

    // ============================================================
    // 2. Знайти середнє зі списку дійсних значень
    // ============================================================
    public static double findAverage(List<Double> numbers) {
        return numbers.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);
    }

    // ============================================================
    // 3. Сортувати список рядків в алфавітному порядку
    // ============================================================
    public static List<String> sortAlphabetically(List<String> strings) {
        return strings.stream()
                .sorted((a, b) -> a.compareToIgnoreCase(b))
                .collect(Collectors.toList());
    }

    // ============================================================
    // 4. Обчислити суму всіх парних чисел
    // ============================================================
    public static int sumOfEvenNumbers(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .mapToInt(Integer::intValue)
                .sum();
    }

    // ============================================================
    // 5. Обчислити факторіал заданого числа
    // ============================================================
    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n не може бути від'ємним");
        return LongStream.rangeClosed(1, n)
                .reduce(1L, (a, b) -> a * b);
    }

    // ============================================================
    // 6. Розрахувати множення ТА підсумовування всіх елементів
    // ============================================================
    public static record ProductAndSum(long product, int sum) {}

    public static ProductAndSum productAndSum(List<Integer> numbers) {
        int sum     = numbers.stream().reduce(0, Integer::sum);
        long product = numbers.stream().mapToLong(Integer::longValue).reduce(1L, (a, b) -> a * b);
        return new ProductAndSum(product, sum);
    }

    // ============================================================
    // 7. Розрахувати квадрат кожного числа у списку
    // ============================================================
    public static List<Integer> squareNumbers(List<Integer> numbers) {
        return numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList());
    }

    // ============================================================
    // 8. Сортувати рядки за довжиною (зростання)
    // ============================================================
    public static List<String> sortByLength(List<String> strings) {
        return strings.stream()
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());
    }

    // ============================================================
    // 9. Підрахувати кількість слів у реченні
    // ============================================================
    public static long countWords(String sentence) {
        if (sentence == null || sentence.isBlank()) return 0L;
        return Arrays.stream(sentence.trim().split("\\s+"))
                .filter(w -> !w.isEmpty())
                .count();
    }

    // ============================================================
    // 10. Знайти перший непорожній рядок у списку
    // ============================================================
    public static Optional<String> findFirstNonEmpty(List<String> strings) {
        return strings.stream()
                .filter(s -> s != null && !s.isEmpty())
                .findFirst();
    }

    // ============================================================
    // 11. Перевірити, чи всі рядки починаються з великої літери
    // ============================================================
    public static boolean allStartWithCapital(List<String> strings) {
        return strings.stream()
                .allMatch(s -> s != null
                        && !s.isEmpty()
                        && Character.isUpperCase(s.charAt(0)));
    }

    // ============================================================
    // 12. Знайти друге за величиною число в списку
    // ============================================================
    public static Optional<Integer> findSecondLargest(List<Integer> numbers) {
        return numbers.stream()
                .distinct()                       // ігноруємо дублікати найбільшого
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
    }

    // ============================================================
    // 13. Знайти найбільше парне число в списку
    // ============================================================
    public static Optional<Integer> findLargestEven(List<Integer> numbers) {
        return numbers.stream()
                .filter(n -> n % 2 == 0)
                .max(Comparator.naturalOrder());
    }

    // ============================================================
    //                     ДЕМОНСТРАЦІЯ
    // ============================================================
    public static void main(String[] args) {
        System.out.println("=== Лабораторна робота №4: Лямбда вирази та Stream API ===\n");

        // --- 1 ---
        List<Integer> nums1 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("1. Непарні числа з " + nums1);
        System.out.println("   → " + filterOddNumbers(nums1) + "\n");

        // --- 2 ---
        List<Double> doubles = List.of(1.5, 2.5, 3.5, 4.5, 5.5);
        System.out.println("2. Середнє значення " + doubles);
        System.out.printf ("   → %.2f%n%n", findAverage(doubles));

        // --- 3 ---
        List<String> words = List.of("банан", "Абрикос", "вишня", "ананас", "груша");
        System.out.println("3. Сортування за алфавітом " + words);
        System.out.println("   → " + sortAlphabetically(words) + "\n");

        // --- 4 ---
        List<Integer> nums4 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println("4. Сума парних чисел з " + nums4);
        System.out.println("   → " + sumOfEvenNumbers(nums4) + "\n");

        // --- 5 ---
        int n = 6;
        System.out.println("5. Факторіал числа " + n);
        System.out.println("   → " + factorial(n) + "\n");

        // --- 6 ---
        List<Integer> nums6 = List.of(1, 2, 3, 4, 5);
        ProductAndSum ps = productAndSum(nums6);
        System.out.println("6. Множення і сума елементів " + nums6);
        System.out.println("   → добуток = " + ps.product() + ", сума = " + ps.sum() + "\n");

        // --- 7 ---
        List<Integer> nums7 = List.of(1, 2, 3, 4, 5);
        System.out.println("7. Квадрати чисел з " + nums7);
        System.out.println("   → " + squareNumbers(nums7) + "\n");

        // --- 8 ---
        List<String> words8 = List.of("кіт", "слон", "їжак", "бегемот", "лев");
        System.out.println("8. Сортування за довжиною " + words8);
        System.out.println("   → " + sortByLength(words8) + "\n");

        // --- 9 ---
        String sentence = "Lambda вирази роблять Java більш функціональною мовою";
        System.out.println("9. Кількість слів у реченні:");
        System.out.println("   \"" + sentence + "\"");
        System.out.println("   → " + countWords(sentence) + "\n");

        // --- 10 ---
        List<String> strings10 = Arrays.asList("", "", "Привіт", "світ", "");
        System.out.println("10. Перший непорожній рядок з " + strings10);
        System.out.println("    → " + findFirstNonEmpty(strings10).orElse("(не знайдено)") + "\n");

        // --- 11 ---
        List<String> allCaps   = List.of("Київ", "Львів", "Одеса", "Харків");
        List<String> notAllCaps = List.of("Київ", "львів", "Одеса");
        System.out.println("11. Чи всі починаються з великої літери?");
        System.out.println("    " + allCaps    + " → " + allStartWithCapital(allCaps));
        System.out.println("    " + notAllCaps + " → " + allStartWithCapital(notAllCaps) + "\n");

        // --- 12 ---
        List<Integer> nums12 = List.of(3, 1, 4, 1, 5, 9, 2, 6, 5, 9);
        System.out.println("12. Друге за величиною число в " + nums12);
        System.out.println("    → " + findSecondLargest(nums12).orElse(-1) + "\n");

        // --- 13 ---
        List<Integer> nums13 = List.of(3, 7, 2, 8, 5, 12, 11, 6);
        System.out.println("13. Найбільше парне число в " + nums13);
        System.out.println("    → " + findLargestEven(nums13).orElse(-1));

        System.out.println("\n=== Усі 13 завдань виконано. ===");
    }
}