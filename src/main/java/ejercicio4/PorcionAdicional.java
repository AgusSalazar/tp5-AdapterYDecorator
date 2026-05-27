package ejercicio4;

public abstract class PorcionAdicional implements Combo {
    protected Combo combo;
    protected double precio;
    protected String descripcion;

    public PorcionAdicional(Combo combo) {
        this.combo = combo;
    }

    @Override
    public abstract double precio();

    @Override
    public abstract String descripcion();
}
