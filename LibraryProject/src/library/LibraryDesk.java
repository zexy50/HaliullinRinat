package library;

public class LibraryDesk {

    public static Book prepareBook(String title, String author,String inventoryNumber, String shelf) {

        Book book = new Book(title, author, inventoryNumber);

        book.moveToShelf(shelf);

        return book;


    }

    public static void checkAccess() {
        Book book = new Book("Хоббит", "Толкин");

        System.out.println(book.author);
        System.out.println(book.inventoryNumber);
        System.out.println(book.shelf);

        book.printInfo();
        book.assignInventoryNumber("B-010");
        book.moveToShelf("A2");

        Book book1 = new Book("Название", "Автор");
        Book book2 = new Book("Название", "Автор", "B-010");
        Book book3 = new Book("Название");

        // System.out.println(book.title); // Ошибка: private поле
        // System.out.println(book.canBorrow()); // Ошибка: private метод
        // Book book4 = new Book(); // Ошибка: private конструктор
}
}