import java.util.Arrays;

public class Biblioteca {
    private String nombre;
    private Libro[] libros;
    private int contador;

    //Constructor
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new Libro[5];
        this.contador = 0;
    }

    //Getter y Setter
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Libro[] getLibros() {
        return libros;
    }

    public void setLibros(Libro[] libros) {
        this.libros = libros;
    }

    public int getContador() {
        return contador;
    }

    public void setContador(int contador) {
        this.contador = contador;
    }

    public boolean agregarLibro(Libro libro){
        if(contador<libros.length){
            libros[contador]=libro;
            contador++;
            return true;
        }else{
            return false;
        }
    }

    //toString()
    @Override
    public String toString() {
        return "Biblioteca{" +
                "nombre='" + nombre + '\'' +
                ", libros=" + Arrays.toString(libros) +
                ", contador=" + contador +
                '}';
    }
}
