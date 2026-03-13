package diagnostic.scanner;

import java.util.List;

/**
 * Adapter that makes LegacyProprietaryECU compatible with ScannerProtocol.
 */
public class ECUAdapter implements ScannerProtocol {

    private final LegacyProprietaryECU legacyEcu;

    public ECUAdapter(LegacyProprietaryECU legacyEcu) {
        this.legacyEcu = legacyEcu;
    }

    @Override
    public String getName() {
        return "Adaptador ECU propietario";
    }

    @Override
    public boolean connect() throws InterruptedException {
        boolean opened = legacyEcu.legacyOpenChannel();
        if (!opened) {
            return false;
        }
        // Use a specific legacy pin as a health check
        boolean ok = legacyEcu.pingLegacyPin(7);
        if (!ok) {
            legacyEcu.legacyCloseChannel();
            return false;
        }
        return true;
    }

    @Override
    public void disconnect() {
        legacyEcu.legacyCloseChannel();
    }

    @Override
    public ScannerData readBasicData() throws InterruptedException {
        ScannerData data = new ScannerData();
        data.setBatteryVoltage(legacyEcu.readLegacyVoltage());
        data.setEngineRpm(legacyEcu.readLegacyRpm());
        data.setCoolantTemperatureC(legacyEcu.readLegacyCoolantTempC());

        String raw = legacyEcu.fetchRawHexData();
        List<String> codes = DiagnosticCodeTranslator.parseRawHexToCodes(raw);
        data.addAllTroubleCodes(codes);
        return data;
    }

    @Override
    public ScannerData readAdvancedData() throws InterruptedException {
        // For the demo, advanced data is just another read with possibly more faults
        ScannerData data = readBasicData();
        // Simulate one extra chance to get an additional code
        String[] possible = new String[] { "P0135", "P0420", "P0300", "P0171" };
        if (Math.random() > 0.6) {
            String extra = possible[(int) (Math.random() * possible.length)];
            data.addTroubleCode(extra);
        }
        return data;
    }
}

