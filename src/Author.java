public class Author implements Runnable {
    private final String authorName; // Имя автора
    private final PublishingHouse publishingHouse; // Издательство

    public Author(String authorName, PublishingHouse publishingHouse) {
        this.authorName = authorName;
        this.publishingHouse = publishingHouse;
    }

    // Метод интерфейса Runnable, который вызывается, когда создается новый поток
    @Override
    public void run() {
        System.out.println("[1] Автор " + authorName + " обратился в издание и ждёт станок");
        publishingHouse.publishBook(authorName);
    }

    // Метод для запуска потоков
    public void start() {
        new Thread(this).start();
    }
}
