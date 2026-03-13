package diagnostic.routine;

import diagnostic.scanner.ScannerData;
import diagnostic.scanner.ScannerProtocol;

/**
 * Refined abstraction that performs a quick scan using basic data.
 */
public class QuickScanRoutine extends DiagnosticRoutine {

    public QuickScanRoutine(ScannerProtocol scanner) {
        super(scanner);
    }

    @Override
    protected String performDiagnostic() throws InterruptedException {
        StringBuilder sb = new StringBuilder();
        sb.append("Modo de escaneo: Escaneo rápido\n\n");
        sb.append("Leyendo datos básicos del vehículo...\n");
        Thread.sleep(1000); // Simulate time spent

        ScannerData data = scanner.readBasicData();
        sb.append("Lectura básica completada.\n\n");

        sb.append(buildEvaluationReport(data, false));
        return sb.toString();
    }
}

