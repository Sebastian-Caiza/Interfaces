public class Pato extends Animal implements Nadador{

    public Pato(String name, int edad) {
        super(name, edad);
    }

    @Override
    public void nadar() {
        System.out.println("*nada en pato*......");
    }

    @Override
    void comer() {
        System.out.println("*comer en pato*......");
    }

    @Override
    void emitirSonido() {
        System.out.println("*Habla en cuack*");
    }
}
