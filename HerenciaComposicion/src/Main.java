public class Main{
    //Gato y Animal = Herencia, porque Gato es un Animal
    //Biblioteca y Libro = Composición, porque Biblioteca tiene un libro
    /*Gerente y Empleado = Podrían ser ambas
        Herencia porque Gerente es un empleado
        Composición porque Gerente tiene un empleado
     */
    public static void main(String[] args) {
        Rueda rueda1 = new Rueda(12);
        Rueda rueda2 = new Rueda(12);
        Bicicleta bicicleta1 = new Bicicleta("1",rueda1,rueda2);
        bicicleta1.mostrarInformacion();

        System.out.println("/////");

        Biblioteca biblioteca = new Biblioteca("Biblioteca 1");
        for (int i = 1; i < 6; i++) {
            Libro libro1 = new Libro("Libro Número " + i);
            boolean agregado = biblioteca.agregarLibro(libro1);

            if (agregado) {
                System.out.println("Añadido correctamente: " + libro1.getNombre());
            } else {
                System.out.println("Error: No se pudo añadir '" + libro1.getNombre());
            }
        }

        System.out.println();
        System.out.println(biblioteca.toString());
    }
}
