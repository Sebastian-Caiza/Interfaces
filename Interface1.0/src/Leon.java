public class Leon extends Animal {


    public Leon(String name, int edad) {
        super(name, edad);
    }

    @Override
    void emitirSonido() {
        System.out.println("*Habla en mamifero*");
    }

    @Override
    void comer() {
        System.out.println("Comer carne......");
    }
}
