import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        DictionaryService latin = new LatinDictionary("latin.txt");
        DictionaryService numeric = new NumericDictionary("numeric.txt");

        latin.load();
        numeric.load();

        DictionaryService current = latin;

        while (true) {
            System.out.println("\n1. Выбрать словарь (1 - Latin, 2 - Numeric)");
            System.out.println("2. Показать все");
            System.out.println("3. Добавить");
            System.out.println("4. Найти");
            System.out.println("5. Удалить");
            System.out.println("0. Выход");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    int dictChoice = scanner.nextInt();
                    current = (dictChoice == 1) ? latin : numeric;
                    break;

                case 2:
                    current.getAll().forEach((k, v) ->
                            System.out.println(k + " -> " + v));
                    break;

                case 3:
                    System.out.print("Ключ: ");
                    String key = scanner.nextLine();
                    System.out.print("Значение: ");
                    String value = scanner.nextLine();

                    try {
                        current.add(key, value);
                        current.save();
                    } catch (Exception e) {
                        System.out.println("Ошибка: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("Ключ: ");
                    System.out.println(current.find(scanner.nextLine()));
                    break;

                case 5:
                    System.out.print("Ключ: ");
                    current.delete(scanner.nextLine());
                    current.save();
                    break;

                case 0:
                    latin.save();
                    numeric.save();
                    return;
            }
        }
    }
}

//финале версион готова !!!