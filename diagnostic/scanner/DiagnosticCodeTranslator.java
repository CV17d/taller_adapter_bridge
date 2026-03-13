package diagnostic.scanner;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Translates raw hex-like trouble codes into Spanish descriptions.
 */
public class DiagnosticCodeTranslator {

    private static final Map<String, String> CODE_DESCRIPTIONS = new HashMap<>();

    static {
        CODE_DESCRIPTIONS.put("P0135", "Fallo en el calentador del sensor de oxígeno (banco 1, sensor 1)");
        CODE_DESCRIPTIONS.put("P0420", "Eficiencia baja del catalizador (banco 1)");
        CODE_DESCRIPTIONS.put("P0300", "Fallo de encendido aleatorio o múltiple");
        CODE_DESCRIPTIONS.put("P0171", "Mezcla pobre (banco 1)");
    }

    public static List<String> parseRawHexToCodes(String raw) {
        List<String> codes = new ArrayList<>();
        if (raw == null || raw.isEmpty()) {
            return codes;
        }

        String[] parts = raw.split("\\|");
        for (String part : parts) {
            String cleaned = part.trim();
            if (cleaned.startsWith("0x") || cleaned.startsWith("0X")) {
                cleaned = cleaned.substring(2);
            }
            if (!cleaned.isEmpty()) {
                codes.add(cleaned);
            }
        }
        return codes;
    }

    /**
     * Builds Spanish human-readable lines including code and description.
     */
    public static List<String> buildSpanishDescriptions(List<String> codes) {
        List<String> result = new ArrayList<>();
        for (String code : codes) {
            String description = CODE_DESCRIPTIONS.get(code);
            if (description == null) {
                description = "Código de avería desconocido";
            }
            result.add(code + " - " + description);
        }
        return result;
    }
}

