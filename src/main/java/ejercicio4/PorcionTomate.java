package ejercicio4;

public class PorcionTomate extends PorcionAdicional {

    public PorcionTomate(Combo combo) {
        super(combo);
    }

    //  Cada porción que se agrega al combo tiene un costo adicional.
    @Override
    public double precio() {
        return combo.precio() + this.precio;
    }

    @Override
    public String descripcion() {
        return combo.descripcion() + this.descripcion;
    }
}
