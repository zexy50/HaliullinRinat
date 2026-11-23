package app;

import library.Book;
import library.LibraryDesk;

public class Main {
    public static void main(String[] args) {

    	Book book1 = new Book("Хоббит", "Толкин");
		Book book2 = new Book("Хоббит", "Толкин");

		Book book3 = LibraryDesk.prepareBook("Остров сокровищ", "Стивенсон", "B-003", "A2");//потому что Book объявлен без public, а Main находится в другом пакете.

		Book book4 = Book.createDemo();//private

		book1.printInfo();
		book2.printInfo();
		book3.printInfo();
		book4.printInfo();

		System.out.println("Всегоё книг: " + Book.getCreatedCount());	

		System.out.println("Первая выдача: " + book1.borrow());
		System.out.println("Повторная выдача: " + book1.borrow());

		book1.printInfo();
		book2.printInfo();

		System.out.println("Выдача второго Хоббита: " + book2.borrow());

		System.out.println("Первый возврат: " + book1.giveBack());
		System.out.println("Повторный возврат: " + book1.giveBack());

		book1.printInfo();
		book2.printInfo();

		Book sameBook = book1;

		System.out.println(sameBook.borrow());
		System.out.println(book1.borrow());
		System.out.println(Book.getCreatedCount());



		Book.checkAccessInside();

		Book book = new Book("Хоббит", "Толкин");
		System.out.println(book.author);

        // System.out.println(book.title); // private
        // System.out.println(book.inventoryNumber); // package-private
        // System.out.println(book.shelf); // protected

        book.printInfo();

        // System.out.println(book.canBorrow()); // private
        // book.assignInventoryNumber("B-010"); // package-private
        // book.moveToShelf("A2"); // protected

        Book book1 = new Book("Название", "Автор");

        // Book book2 = new Book("Название", "Автор", "B-010"); // package-private
        // Book book3 = new Book("Название"); // protected
        // Book book4 = new Book(); // private


    }


}