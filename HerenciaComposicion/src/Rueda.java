public class Rueda {
    private double diametro;

    //Constructor
    public Rueda(double diametro) {
        if (diametro > 0) {
            this.diametro = diametro;
        } else {
            throw new IllegalArgumentException("El diámetro debe ser mayor que 0.");
        }
    }

    //Getter y Setter
    public double getDiametro() {
        return diametro;
    }

    public void setDiametro(double diametro) {
        if(diametro>0){
            this.diametro = diametro;
        } else {
            throw new IllegalArgumentException("El diámetro debe ser mayor que 0.");
        }
    }

    @Override
    public String toString() {
        return "Rueda{" +
                "diametro=" + diametro +
                '}';
    }
}
