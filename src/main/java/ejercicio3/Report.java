package ejercicio3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Report implements IntReport {
    private String reporte;

    public Report(String reporte) {
        this.reporte = reporte;
    }

    @Override
    public void export(File file) {
        if (file == null) {
            throw new IllegalArgumentException(
                    "File es NULL; no puedo exportar..."
            );
        }
        // Exportar el reporte a un archivo.
        try (FileWriter writer = new FileWriter(file)) {
            writer.write(this.reporte);
        } catch (IOException e) {
            throw new RuntimeException("Error al exportar el archivo: " + e.getMessage(), e);
        }
    }
}
