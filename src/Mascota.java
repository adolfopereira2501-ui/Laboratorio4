public class Mascota {
    protected String nombre;
    protected int edad;

    public Mascota(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void hacerSonido(){
        System.out.println("La mascota hace un ruido");
    }

    public void mostrarinfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
    }


}
