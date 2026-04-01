public class Book {
    // ATRIBUTOS
    private String title;
    private String author;
    private int year;
    private boolean isAvailable;

    // CONSTRUCTOR POR DEFECTO
    public Book() {
        this.isAvailable = true;
    }

    // CONSTRUCTOR CON PARAMETROS
    public Book(String title, int year, String author) {
        this.title = title;
        this.year = year;
        this.author = author;
        this.isAvailable = true;
    }

    // MÉTODO MOSTRAR INFORMACIÓN: muestra los datos del libro
    public void mostrarInformacion(){
        if (isAvailable) {
            System.out.println("Título: \"" + title + "\" por: " + author + " (" + year + ")" + " -- [DISPONIBLE]");
        } else {
            System.out.println("Título: \"" + title + "\" por: " + author + " (" + year + ")" + " -- [NO DISPONIBLE]");
        }
    }

    // MÉTODO PRESTAR: cambia el estado a no disponible
    public void prestarLibro() {
        if (isAvailable) {
            isAvailable = false;
            System.out.println("El libro \"" + title + "\" ha sido prestado con éxito!");
        } else {
            System.out.println("El libro \"" + title + "\" no se encuentra disponible en este momento :(.");
        }
    }

    // MÉTODO DEVOLVER: cambia el estado a disponible
    public void devolverLibro(){
        if (!isAvailable) {
            isAvailable = true;
            System.out.println("El libro \"" + title + "\" ha sido devuelto. Gracias!");
        }
    }

    // MÉTODO BUSCAR: busca el libro según criterio - Sobrecarga de método
    public void buscarLibro(String title) {
        if (this.title.equalsIgnoreCase(title)) {
            System.out.println("Libro encontrado:");
            mostrarInformacion();
        }
    }

    public void buscarLibro(int year) {
        if (this.year == year) {
            System.out.println("Libro encontrado:");
            mostrarInformacion();
        }
    }

    // GETTERS
    public String getTitle(){ return title;}
    public String getAuthor(){ return author;}
    public int getYear(){ return year;}
    public boolean getAvailable(){ return isAvailable;}

    // SETTERS
    public void setTitle(String title) {this.title = title;}
    public void setAuthor(String author) {this.author = author;}
    public void setYear(int year) {this.year = year;}
}