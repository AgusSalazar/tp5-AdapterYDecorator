package ejercicio1;

public class MotorAdapter extends Motor{
    private Electrico motor;

    public MotorAdapter(Electrico motor) {
        this.motor = motor;
    }

    @Override
    public void arrancar() {
        this.motor.conectar();
        this.motor.activar();
        this.encendido = true;
    }

    @Override
    public void acelerar() {
        if(encendido) {
            this.motor.moverMasRapido();
        }else{
            System.out.println("No se puede hacelerar, no se encuentra encendido");
        }
    }

    @Override
    public void apagar() {
        this.motor.detener();
        this.motor.desconectar();
        this.encendido = false;
    }
}
