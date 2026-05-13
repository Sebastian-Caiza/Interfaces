public class Aguila extends Animal implements Volador{

    public Aguila(String name, int edad) {
        super(name, edad);
    }

    @Override
    void emitirSonido() {
        System.out.println("*Habla en ave*");
    }

    @Override
    void comer() {
        System.out.println("Cazando......");
    }

    @Override
    public void volar() {

    }
}
