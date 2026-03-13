package diagnostic.routine;

import diagnostic.scanner.ScannerData;
import diagnostic.scanner.ScannerProtocol;

/**
 * Refined abstraction that performs a deeper analysis using advanced data.
 */
public class DeepAnalysisRoutine extends DiagnosticRoutine {

    public DeepAnalysisRoutine(ScannerProtocol scanner) {
        super(scanner);
    }

    @Override
    protected String performDiagnostic() throws InterruptedException {
        StringBuilder sb = new StringBuilder();
        sb.append("Modo de escaneo: Análisis profundo\n\n");
        sb.append("Ejecutando primera pasada de lectura básica...\n");
        Thread.sleep(1000);

        ScannerData basicData = scanner.readBasicData();
        sb.append("Primera pasada completada.\n\n");

        sb.append("Ejecutando segunda pasada de lectura avanzada...\n");
        Thread.sleep(1200);

        ScannerData advancedData = scanner.readAdvancedData();
        // Combine both sets of codes, retaining advanced sensor values
        advancedData.addAllTroubleCodes(basicData.getTroubleCodes());

        sb.append("Lectura avanzada completada.\n\n");
        sb.append(buildEvaluationReport(advancedData, true));
        return sb.toString();
    }
}

