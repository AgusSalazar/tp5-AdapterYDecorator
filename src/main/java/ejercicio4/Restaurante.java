package ejercicio4;

public class Restaurante {
    public static void main(String[] args) {
        Combo basico = new ComboBasico(1200.0, "Combo Basico: Hamburguesa simple y gaseosa");
        Combo especial = new ComboEspecial(2200.0, "Combo Especial: Hamburguesa triple y papas");

        System.out.println("\n< Pedido 1 >\n");

        Combo p1 = new PedidoBuilder(basico).conPorcionQueso().conPorcionCarne().conPorcionPapas().build();

        System.out.println("Detalles del pedido:");
        System.out.println("Descripcion: " + p1.descripcion());
        System.out.println("Total: $" + p1.precio());

        System.out.println("\n< Pedido 2 >\n");

        Combo p2 = new PedidoBuilder(especial).conPorcionCarne().conPorcionTomate().conPorcionQueso().conPorcionPapas().build();
        System.out.println("Detalles del pedido:");
        System.out.println("Descripcion: " + p2.descripcion());
        System.out.println("Total: $" + p2.precio());
    }
}
