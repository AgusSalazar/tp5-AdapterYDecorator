package ejercicio3;

import java.io.File;

public class Main {
    public static void main(String[] args) {
        File archPrueba = new File("archivo_prueba.txt");

        IntReport rep = new Report("reporte nuevo");

        IntReport repValidado = new ValidacionDecorator(rep);
        repValidado.export(archPrueba);
    }
}
