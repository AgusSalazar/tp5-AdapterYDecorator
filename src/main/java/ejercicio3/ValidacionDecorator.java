package ejercicio3;

import java.io.File;

public class ValidacionDecorator extends ReportDecorator {

    public ValidacionDecorator(IntReport report) {
        super(report);
    }

    @Override
    public void export(File file) {
        if (file != null && file.exists()) {
            throw new IllegalArgumentException("El archivo ya existe y este reporte NO permite sobrescribir.");
        }
        super.export(file);
    }
}
