package diagnostic.routine;

import diagnostic.scanner.DiagnosticCodeTranslator;
import diagnostic.scanner.ScannerData;
import diagnostic.scanner.ScannerProtocol;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Abstraction side of the Bridge pattern.
 * Delegates concrete hardware communication to a ScannerProtocol.
 */
public abstract class DiagnosticRoutine {

    protected final ScannerProtocol scanner;

    public DiagnosticRoutine(ScannerProtocol scanner) {
        this.scanner = scanner;
    }

    /**
     * Template method that wraps connection handling and calls the specific routine.
     */
    public final String runRoutine() throws InterruptedException {
        StringBuilder report = new StringBuilder();

        report.append("=== Sistema inteligente de diagnóstico de vehículos ===\n");
        report.append("Hora de inicio: ")
              .append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")))
              .append("\n");
        report.append("Escáner seleccionado: ").append(scanner.getName()).append("\n\n");

        report.append("Intentando conectar con el vehículo...\n");
        if (!scanner.connect()) {
            report.append("ERROR: No se pudo establecer conexión con el vehículo.\n");
            return report.toString();
        }

        try {
            report.append("Conexión establecida correctamente.\n\n");
            report.append(performDiagnostic());
        } finally {
            scanner.disconnect();
            report.append("\nConexión finalizada.\n");
        }

        return report.toString();
    }

    /**
     * Implemented by refined abstractions. Must build a Spanish report.
     */
    protected abstract String performDiagnostic() throws InterruptedException;

    /**
     * Common logic to evaluate pass/fail based on sensors and codes.
     */
    protected String buildEvaluationReport(ScannerData data, boolean isDeepAnalysis) {
        StringBuilder sb = new StringBuilder();
        sb.append("Resultados de sensores:\n");
        sb.append(String.format(" - Voltaje de batería: %.2f V\n", data.getBatteryVoltage()));
        sb.append(String.format(" - RPM del motor: %d rpm\n", data.getEngineRpm()));
        sb.append(String.format(" - Temperatura del refrigerante: %d °C\n", data.getCoolantTemperatureC()));

        java.util.List<String> codes = data.getTroubleCodes();
        sb.append("\nCódigos de avería detectados:\n");
        if (codes.isEmpty()) {
            sb.append(" - No se detectaron códigos de avería almacenados.\n");
        } else {
            java.util.List<String> descriptions = DiagnosticCodeTranslator.buildSpanishDescriptions(codes);
            for (String line : descriptions) {
                sb.append(" - ").append(line).append("\n");
            }
        }

        boolean pass = true;
        StringBuilder reasons = new StringBuilder();

        if (data.getBatteryVoltage() < 12.0) {
            pass = false;
            reasons.append(" • Voltaje de batería por debajo de 12.0 V.\n");
        }
        if (data.getCoolantTemperatureC() > 105) {
            pass = false;
            reasons.append(" • Temperatura del refrigerante excesiva.\n");
        }
        if (!codes.isEmpty()) {
            pass = false;
            reasons.append(" • Se detectaron códigos de avería activos.\n");
        }

        sb.append("\nEvaluación global del vehículo:\n");
        if (pass) {
            sb.append(" - ESTADO: APROBADO.\n");
            sb.append("   No se detectaron problemas críticos en este momento.\n");
        } else {
            sb.append(" - ESTADO: REQUIERE ATENCIÓN.\n");
            sb.append("   Motivos:\n");
            sb.append(reasons);
            if (isDeepAnalysis) {
                sb.append("   Se recomienda un diagnóstico detallado en taller especializado.\n");
            } else {
                sb.append("   Considere realizar un análisis más profundo.\n");
            }
        }

        return sb.toString();
    }
}

