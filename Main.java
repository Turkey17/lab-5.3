
import java.util.Scanner;

// Main class
public class Main {
    public static void main(String[] args) {
        Scanner scnr = new Scanner(System.in);

        // First book (Book class)
        Book book1 = new Book();
        book1.setTitle(scnr.nextLine());
        book1.setAuthor(scnr.nextLine());
        book1.setPublisher(scnr.nextLine());
        book1.setPublicationDate(scnr.nextLine());

        // Second book (Encyclopedia class)
        Encyclopedia book2 = new Encyclopedia();
        book2.setTitle(scnr.nextLine());
        book2.setAuthor(scnr.nextLine());
        book2.setPublisher(scnr.nextLine());
        book2.setPublicationDate(scnr.nextLine());
        book2.setEdition(scnr.nextLine());
        book2.setNumberOfPages(Integer.parseInt(scnr.nextLine()));

        // Output
        book1.printInfo();
        book2.printInfo();
    }
}