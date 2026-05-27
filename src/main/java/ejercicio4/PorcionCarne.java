package ejercicio4;

// Los decoradores deben proporcionar su pripio comportamiento y ademas usar el metodo de su objeto compuesto (que seria el combo)
public class PorcionCarne extends PorcionAdicional {

    public PorcionCarne(Combo combo) {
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
