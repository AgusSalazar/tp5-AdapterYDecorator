package ejercicio1;

public abstract class Motor {
    protected boolean encendido = false;

    public abstract void arrancar();
    public abstract void acelerar();
    public abstract void apagar();
}
