package diagnostic.scanner;

import java.util.List;

/**
 * Simulated WiFi OBD2 scanner implementing ScannerProtocol.
 */
public class WifiOBDScanner implements ScannerProtocol {

    private boolean connected = false;

    @Override
    public String getName() {
        return "OBD2 WiFi";
    }

    @Override
    public boolean connect() throws InterruptedException {
        // Simulate WiFi discovery and connection
        Thread.sleep(600);
        connected = Math.random() > 0.1; // 90% success
        return connected;
    }

    @Override
    public void disconnect() {
        connected = false;
    }

    @Override
    public ScannerData readBasicData() throws InterruptedException {
        if (!connected) {
            throw new IllegalStateException("WiFi scanner is not connected.");
        }
        Thread.sleep(500);

        ScannerData data = new ScannerData();
        // 11.7V to 14.2V
        data.setBatteryVoltage(11.7 + (14.2 - 11.7) * Math.random());
        // 650 to 3200 rpm
        data.setEngineRpm(650 + (int) ((3200 - 650) * Math.random()));
        // 75°C to 108°C
        data.setCoolantTemperatureC(75 + (int) ((108 - 75) * Math.random()));

        // Random chance of codes
        if (Math.random() > 0.6) {
            List<String> codes = DiagnosticCodeTranslator.parseRawHexToCodes("0xP0420");
            data.addAllTroubleCodes(codes);
        }
        return data;
    }

    @Override
    public ScannerData readAdvancedData() throws InterruptedException {
        if (!connected) {
            throw new IllegalStateException("WiFi scanner is not connected.");
        }
        Thread.sleep(800);

        ScannerData data = readBasicData();
        // Additional advanced findings
        if (Math.random() > 0.5) {
            List<String> extra = DiagnosticCodeTranslator.parseRawHexToCodes("0xP0135|0xP0300");
            data.addAllTroubleCodes(extra);
        }
        return data;
    }
}

