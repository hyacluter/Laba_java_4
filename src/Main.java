import java.util.*;
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        while (true) {
            System.out.println("\nМЕНЮ");
            System.out.println("1. Обобщённая коробка");
            System.out.println("2. Сравнимое");
            System.out.println("3. Поиск максимума");
            System.out.println("4. Функция (map)");
            System.out.println("5. Фильтр");
            System.out.println("6. Сокращение (reduce)");
            System.out.println("7. Коллекционирование");
            System.out.println("0. Выход");
            System.out.print("Выбор: ");
            int choice = readInt();
            switch (choice) {
                case 1->boxDemo();
                case 2->comparableDemo();
                case 3->maxDemo();
                case 4->mapDemo();
                case 5->filterDemo();
                case 6->reduceDemo();
                case 7->collectDemo();
                case 0->{ System.out.println("Выход..."); return; }
                default->System.out.println("Неверный выбор");
            }
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            }
            catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            }
            catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }

    private static void boxDemo() {
        System.out.println("\nОбобщённая коробка");
        Box<Integer> box = new Box<>();
        System.out.println("Пустая? " + box.isEmpty());
        System.out.print("Введите целое число для хранения: ");
        int val = readInt();
        box.put(val);
        System.out.println("Коробка: " + box);
        System.out.println("Извлечённое значение: " + extract(box));
        System.out.println("После извлечения пустая? " + box.isEmpty());
        System.out.print("Снова введите число: ");
        int val2 = readInt();
        box.put(val2);
        System.out.println("Пробуем положить ещё одно в непустую коробку...");
        try {
            box.put(999);
        }
        catch (IllegalStateException e) {
            System.out.println("Исключение: " + e.getMessage());
        }
    }

    private static <T> T extract(Box<T> box) {
        return box.get();
    }

    private static void comparableDemo() {
        System.out.println("\nСравнимое");
        System.out.print("Введите целое число A: ");
        int a = readInt();
        System.out.print("Введите целое число B: ");
        int b= readInt();
        ComparableRef<Integer> cmpInt = other-> Integer.compare(a, other);
        System.out.println("сравнить(" + b + ") = " + cmpInt.compare(b));
        ComparableRef<String> cmpStr = other-> Integer.compare(a, other.length());
        System.out.print("Введите строку: ");
        String s = scanner.nextLine();
        System.out.println("сравнить(\"" +s+ "\") = " + cmpStr.compare(s));
    }

    private static void maxDemo() {
        System.out.println("\nПоиск максимума");
        System.out.print("Сколько коробок создать? ");
        int n = readInt();
        List<Box<? extends Number>> boxes = new ArrayList<>();
        for (int i=0; i<n; i++) {
            System.out.print("Введите число #" + (i+1) + ": ");
            double d = readDouble();
            Box<Double> b = new Box<>(d);
            boxes.add(b);
        }
        System.out.println("Максимум: " + MaxFinder.findMax(boxes));
    }

    private static void mapDemo() {
        System.out.println("\nФункция");
        System.out.println("1) Длины строк");
        List<String> strs = new ArrayList<>(List.of("qwerty", "asdfg", "zx"));
        System.out.println("Исходный: " + strs);
        System.out.println("Результат: " + Mapper.map(strs, String::length));
        System.out.println("2) Модули чисел");
        List<Integer> nums = new ArrayList<>(List.of(1, -3, 7));
        System.out.println("Исходный: " + nums);
        System.out.println("Результат: " + Mapper.map(nums, Math::abs));
        System.out.println("3) Максимумы массивов");
        List<int[]> arrays = new ArrayList<>();
        arrays.add(new int[]{1, 5, 3});
        arrays.add(new int[]{-1, -2, -3});
        arrays.add(new int[]{10, 20, 0});
        System.out.println("Исходные массивы: " + arraysToString(arrays));
        List<Integer> maxs = Mapper.map(arrays, arr -> Arrays.stream(arr).max().orElse(0));
        System.out.println("Результат: " + maxs);
    }

    private static String arraysToString(List<int[]> arrays) {
        StringBuilder sb = new StringBuilder("[");
        for (int i =0; i<arrays.size(); i++) {
            sb.append(Arrays.toString(arrays.get(i)));
            if (i < arrays.size()-1)
                sb.append(", ");
        }
        return sb.append("]").toString();
    }

    private static void filterDemo() {
        System.out.println("\nФильтр");
        System.out.println("1) Строки длиной >= 3");
        List<String> strs = new ArrayList<>(List.of("qwerty", "asdfg", "zx"));
        System.out.println("Исходный: " + strs);
        System.out.println("Результат: " + Filter.filter(strs, s -> s.length() >= 3));
        System.out.println("2) Только отрицательные числа");
        List<Integer> nums = new ArrayList<>(List.of(1, -3, 7));
        System.out.println("Исходный: " + nums);
        System.out.println("Результат: " + Filter.filter(nums, n -> n < 0));
        System.out.println("3) Массивы без положительных элементов");
        List<int[]> arrays = new ArrayList<>();
        arrays.add(new int[]{1, 2});
        arrays.add(new int[]{-1, -2, -3});
        arrays.add(new int[]{-4, 0});
        arrays.add(new int[]{5});
        System.out.println("Исходные массивы: " + arraysToString(arrays));
        List<int[]> filtered = Filter.filter(arrays, arr -> Arrays.stream(arr).noneMatch(x -> x > 0));
        System.out.println("Результат: " + arraysToString(filtered));
    }

    private static void reduceDemo() {
        System.out.println("\nСокращение");
        System.out.println("1) Конкатенация строк");
        List<String> strs = List.of("qwerty", "asdfg", "zx");
        System.out.println("Результат: " + ReducerUtil.reduce(strs, "", String::concat));
        System.out.println("2) Сумма чисел");
        List<Integer> nums = List.of(1, -3, 7);
        System.out.println("Результат: " + ReducerUtil.reduce(nums, 0, Integer::sum));
        System.out.println("3) Общее количество элементов в списках");
        List<List<Integer>> lists = List.of(
                List.of(1, 2, 3),
                List.of(4, 5),
                List.of()
        );
        List<Integer> sizes = Mapper.map(lists, List::size);
        int total = ReducerUtil.reduce(sizes, 0, Integer::sum);
        System.out.println("Общее количество: " + total);
    }

    private static void collectDemo() {
        System.out.println("\nКоллекционирование");
        System.out.println("1) Положительные и отрицательные");
        List<Integer> nums = List.of(1, -3, 7, -5, 2);
        Map<String, List<Integer>> split = Collector.collect(
                nums, HashMap::new,
                (map, v) -> map.computeIfAbsent(v >= 0 ? "pos" : "neg",k -> new ArrayList<>()).add(v));
        System.out.println(split);
        System.out.println("2) Группировка строк по длине");
        List<String> strs = List.of("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLen = Collector.collect(
                strs, HashMap::new,
                (map, v) -> map.computeIfAbsent(v.length(),k -> new ArrayList<>()).add(v));
        System.out.println(byLen);
        System.out.println("3) Уникальные элементы (набор)");
        List<String> dup = List.of("qwerty", "asdfg", "qwerty", "qw");
        Set<String> set = Collector.collect(dup, HashSet::new, Set::add);
        System.out.println(set);
    }
}
