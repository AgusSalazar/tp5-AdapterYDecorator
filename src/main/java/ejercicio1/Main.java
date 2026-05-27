package ejercicio1;

public class Main {
    public static void main(String[] args) {
        Motor comun = new Comun();

        System.out.println("\nComun:");
        comun.arrancar();
        comun.acelerar();
        comun.acelerar();
        comun.apagar();

        Electrico electrico = new Electrico();
        MotorAdapter mElectrico = new MotorAdapter(electrico);

        System.out.println("\nElectrico:");
        mElectrico.arrancar();
        mElectrico.acelerar();
        mElectrico.acelerar();
        mElectrico.apagar();
        mElectrico.acelerar();

    }
}
