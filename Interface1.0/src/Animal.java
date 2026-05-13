abstract class Animal {

    protected String name;
    protected int edad;

    public Animal(String name, int edad) {
        this.name = name;
        this.edad = edad;
    }

    abstract void emitirSonido();
    abstract void comer();

}
