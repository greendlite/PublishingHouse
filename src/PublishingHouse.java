import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class PublishingHouse {
    // Семафор моделирует количество станков в издательстве и тем самым ограничивает количество одновременно печатающих авторов
    private final Semaphore semaphore;

    // Конструктор принимает количество станков
    public PublishingHouse(int count) {
        this.semaphore = new Semaphore(count);
    }

    // Метод для печати книги автором
    public void publishBook(String authorName) {
        try {
            // Автор пытается занять станок в течение 2 секунд
            if (semaphore.tryAcquire(2000, TimeUnit.MILLISECONDS)) {
                System.out.println("[2] Автор " + authorName + " получил станок");
                Thread.sleep(300); // Пауза перед началом печати
                System.out.println("[3] Автор " + authorName + " начал печать");
                Thread.sleep(5000); // Имитация процесса печати
                System.out.println("[4] Автор " + authorName + " закончил печать");
                Thread.sleep(300); // Пауза перед освобождением станка
                semaphore.release(); // Освобождение станка
                System.out.println("[5] Автор " + authorName + " освободил станок");
            } else {
                // Если автор не дождался станка, то он уходит
                System.out.println("Автор " + authorName + " ушёл в другое издательство");
            }
        } catch (InterruptedException e) {
            // Если поток прервался
            System.out.println("Печать автора " + authorName + " была прервана");
        }
    }
}
