public class Bicicleta {
    private String marca;
    private Rueda delantera;
    private Rueda trasera;

    //constructor
    public Bicicleta(String marca, Rueda trasera, Rueda delantera) {
        this.marca = marca;
        this.trasera = trasera;
        this.delantera = delantera;
    }

    //Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Rueda getDelantera() {
        return delantera;
    }

    public void setDelantera(Rueda delantera) {
        this.delantera = delantera;
    }

    public Rueda getTrasera() {
        return trasera;
    }

    public void setTrasera(Rueda trasera) {
        this.trasera = trasera;
    }

    public void mostrarInformacion(){
        System.out.println("Marca: " + marca);
        System.out.println("RuedaDelantera: " + delantera);
        System.out.println("Rueda trasera: "+ trasera);
    }
    //toString()
    @Override
    public String toString() {
        return "Bicicleta{" +
                "marca='" + marca + '\'' +
                ", ruedaDelantera=" + delantera +
                ", ruedaTrasera=" + trasera +
                '}';
    }
}
