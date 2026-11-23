package library;

public class Book {
    private String title;
    public String author;
    String inventoryNumber;
    protected String shelf = "Не назначена";
    private boolean borrowed;
    private static int createdCount;

    //1 конст
    public Book(String title, String author) {
        this(title, author, "Без номера");
    }
    //2 конст
    Book(String title, String author, String inventoryNumber) {
        this.title = title;
        this.author = author;
        this.inventoryNumber = inventoryNumber;
        createdCount++;
    }
    //3конст
    protected Book(String title) {
        this(title, "Неизвестен", "Без номера");
    }
    //4 конс
    private Book() {
        this("Демонстрационная книга", "Неизвестен");
    }
    //1 метод
    private boolean canBorrow() {
        return !borrowed;
    }
    //2 метод
    public boolean borrow() {
        if (canBorrow()) {
            borrowed = true;
            return true;
        }
        return false;
    }
    //3 метод
    public boolean giveBack() {
        if (borrowed) {
            borrowed = false;
            return true;
        }
        return false;
    }
    //4 метод
    public String getTitle() {
        return title;
    }
    // 5 метод
    public void printInfo() {
        System.out.println("Название: " + title);
        System.out.println("Автор: " + author);
        System.out.println("Инвентарный номер: " + inventoryNumber);
        System.out.println("Полка: " + shelf);
        System.out.println("Состояние: " + (borrowed ? "Выдана" : "Свободна"));
        System.out.println();
    }
    //6 метод
    void assignInventoryNumber(String number) {
        inventoryNumber = number;
    }
    //7 метод
    protected void moveToShelf(String shelf) {
        this.shelf = shelf;
    }
    //8 метод
    public static int getCreatedCount() {
        return createdCount;
    }
    //9 метод
    public static Book createDemo() {
        return new Book();
    }

    public static void checkAccessInside() {
    	Book book = new Book("Хоббит", "Толкин");

    	System.out.println(book.author);
    	System.out.println(book.title);
    	System.out.println(book.inventoryNumber);
    	System.out.println(book.shelf);

	    book.printInfo();
	    System.out.println(book.canBorrow());
	    book.assignInventoryNumber("B-100");
	    book.moveToShelf("A4");

	    Book book1 = new Book("Название", "Автор");
	    Book book2 = new Book("Название", "Автор", "B-010");
	    Book book3 = new Book("Название");
	    Book book4 = new Book();
	}

}