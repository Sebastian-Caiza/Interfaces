public class Pinguino extends Animal {

    public Pinguino(String name, int edad) {
        super(name, edad);
    }

    @Override
    void emitirSonido() {
        System.out.println("*Habla en pinguino");
    }

    @Override
    void comer() {
        System.out.println("Comer......");
    }
}
