package ejercicio3;

import java.io.File;

public class ReportDecorator implements IntReport {
    private IntReport report;

    public ReportDecorator(IntReport report) {
        this.report = report;
    }

    @Override
    public void export(File file) {
        this.report.export(file);
    }
}
