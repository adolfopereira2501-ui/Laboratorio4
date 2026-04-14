public class Perro extends Mascota {
    private String raza;

    public Perro(String nombre, int edad, String raza) {
        super(nombre, edad);
        this.raza = raza;
    }

    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("Guao guao");
    }

    public void mostrarinfo(){
        super.mostrarinfo();
        System.out.println("Raza: "+this.raza);
    }
}
