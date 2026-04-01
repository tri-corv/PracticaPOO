public class Library {
    // ATRIBUTOS
    private String name;
    private Book[] books;
    private int count; // cuántos libros hay
    private static final int MAX_BOOKS = 10;

    // CONSTRUCTOR por defecto
    public Library(){}

    // CONSTRUCTOR con parametros
    public Library(String name) {
        this.name = name;
        this.count = 0;
        this.books = new Book[MAX_BOOKS];
    }

    // MÉTODO AGREGAR LIBRO
    public void agregarLibro(Book book) {
        if(count < MAX_BOOKS) {
            books[count] = book;
            count++;
            System.out.println("El libro ha sido agregado correctamente.");
        } else {
            System.out.println("La biblioteca está llena.");
        }
    }

    // MÉTODO MOSTRAR LIBROS
    public void mostrarLibro(){
        if (count == 0) {
            System.out.println("No hay libros en la biblioteca :(");
            return;
        }

        for (int i = 0; i < count; i++) {
            books[i].mostrarInformacion();
            System.out.println();
        }
    }

    // MÉTODO BUSCAR LIBRO
    public void buscarLibro(String title) {
        boolean found = false;

        for(int i = 0; i < count; i++){
            if(books[i].getTitle().equalsIgnoreCase(title)) {
                books[i].mostrarInformacion();
                found = true;
            }
        }

        if (!found) {
            System.out.println("El libro no ha sido encontrado.");
        }
    }

    // MÉTODO PRESTAR LIBRO
    public void prestarLibroBiblioteca(String title){
        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                books[i].prestarLibro();
                return;
            }
        }
        System.out.println("Libro no encontrado.");
    }
}