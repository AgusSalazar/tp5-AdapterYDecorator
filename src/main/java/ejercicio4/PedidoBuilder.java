package ejercicio4;

public class PedidoBuilder {
    private Combo comboActual;

    public PedidoBuilder(Combo comboActual) {
        this.comboActual = comboActual;
    }

    public PedidoBuilder conPorcionQueso(){
        this.comboActual = new PorcionQueso(this.comboActual);
        return this;
    }

    public PedidoBuilder conPorcionPapas(){
        this.comboActual = new PorcionPapas(this.comboActual);
        return this;
    }

    public PedidoBuilder conPorcionCarne(){
        this.comboActual = new PorcionCarne(this.comboActual);
        return this;
    }

    public PedidoBuilder conPorcionTomate(){
        this.comboActual = new PorcionTomate(this.comboActual);
        return this;
    }

    public Combo build(){
        return this.comboActual;
    }
}
