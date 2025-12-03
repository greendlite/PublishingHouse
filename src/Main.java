import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ввод количества станков (ограниченных ресурсов издательства)
        System.out.println("Введите количество станков для печати:");
        System.out.print(">");
        int machineCount = sc.nextInt();
        PublishingHouse publishingHouse = new PublishingHouse(machineCount);

        // Ввод количества авторов
        System.out.println("Введите количество авторов:");
        System.out.print(">");
        int authorCount = sc.nextInt();

        // Создание списка авторов
        List<Author> authors = new ArrayList<>();
        for (int i = 0; i < authorCount; i++) {
            System.out.println("Введите имя #" + (i + 1) + " автора:");
            System.out.print(">");
            String authorName = sc.next();

            // Добавление автора в список и связывание его с издательством
            authors.add(new Author(authorName, publishingHouse));
        }

        // Запуск всех авторов как отдельных потоков
        for (Author a : authors) {
            a.start();
        }
    }
}
