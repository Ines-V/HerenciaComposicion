import java.sql.SQLOutput;

public class Libro {
    private String titulo;

    //Constructor
    public Libro(String nombre) {
        this.titulo = nombre;
    }

    //Getter y Setter
    public String getNombre() {
        return titulo;
    }

    public void setNombre(String nombre) {
        this.titulo = nombre;
    }

    //toString()
    @Override
    public String toString() {
        return "Libro{" +
                "nombre='" + titulo + '\'' +
                '}';
    }

    public void mostrarLibro(){
        System.out.println("Titulo: " + titulo);
    }
}
