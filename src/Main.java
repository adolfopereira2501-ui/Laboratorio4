public class Main {
    public static void main(String[] args){
        Perro perro=new Perro("Rex",4,"bulldog");
        Gato gato=new Gato("Bigotes",3,true);

        perro.hacerSonido();
        perro.mostrarinfo();
        gato.hacerSonido();
        gato.mostrarinfo();
    }
}
