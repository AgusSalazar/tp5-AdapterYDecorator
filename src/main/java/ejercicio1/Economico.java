package ejercicio1;

public class Economico extends Motor{

    @Override
    public void arrancar() {
        if(!encendido){
            encendido = true;
            System.out.println("Arrancando...");
        }else{
            System.out.println("Rruummm");
        }
    }

    @Override
    public void acelerar() {
        if(encendido){
            System.out.println("Rruummm...");
        }else{
            System.out.println("Se encuentra apagado...");
        }
    }

    @Override
    public void apagar() {
        if(encendido){
            encendido = false;
            System.out.println("Apagando...");
        }else{
            System.out.println("Ya se encuentra apagado");
        }
    }
}
