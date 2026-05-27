package ejercicio1;

// se debe adaptar esta clase de motor
public class Electrico {
    private boolean conectado = false;
    private boolean activo = false;

    public void conectar() {
        this.conectado = true;
        System.out.println("Conectando...");
    }

    public void activar() {
        if (conectado) {
            this.activo = true;
            System.out.println("Activando...");
        } else {
            System.out.println("No se puede activar si no esta conectado al enchufe");
        }
    }

    public void moverMasRapido() {
        if (activo) {
            System.out.println("Incrementando la frecuencia...");
        } else {
            System.out.println("El motor no esta activo");
        }
    }

    public void detener() {
        if (activo) {
            this.activo = false;
            System.out.println("Deteniendo...");
        }
    }

    public void desconectar() {
        this.conectado = false;
        System.out.println("Desconectando...");
    }
}
