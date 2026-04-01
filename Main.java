//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Library library = new Library("Biblioteca Central");

        Book book1 = new Book();
        book1.setTitle("The Shining");
        book1.setAuthor("Stephen King");
        book1.setYear(1980);

        Book book2 = new Book("The Analyst", 2002, "John Katzenbach");
        Book book3 = new Book("The Girl On The Train", 2015, "Paula Hawkins");

        library.agregarLibro(book1);
        library.agregarLibro(book2);
        library.agregarLibro(book3);

        library.mostrarLibro();

        book2.buscarLibro(2002);
        library.buscarLibro("The Shining");

        library.prestarLibroBiblioteca("The Analyst");
        book2.devolverLibro();


    }
}