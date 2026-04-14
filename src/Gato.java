public class Gato extends Mascota{
    private boolean esDeinterior;

    public Gato(String nombre, int edad, boolean esDeinterior) {
        super(nombre, edad);
        this.esDeinterior = esDeinterior;
    }

    public void hacerSonido(){
        super.hacerSonido();
        System.out.println("Meow meow");
    }

    public void mostrarinfo(){
        super.mostrarinfo();
        if(this.esDeinterior){
            System.out.println("Es de interior");
        }else{
            System.out.println("No es de interior");
        }
    }

}
