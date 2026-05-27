package ejercicio4;

public class PorcionPapas extends PorcionAdicional {
    public PorcionPapas(Combo combo) {
        super(combo);
    }

    @Override
    public double precio() {
        return combo.precio() + this.precio;
    }

    @Override
    public String descripcion() {
        return combo.descripcion() + this.descripcion;
    }
}
