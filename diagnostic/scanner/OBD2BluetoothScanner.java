package diagnostic.scanner;

import java.util.List;

/**
 * Simulated Bluetooth OBD2 scanner implementing ScannerProtocol.
 */
public class OBD2BluetoothScanner implements ScannerProtocol {

    private boolean connected = false;

    @Override
    public String getName() {
        return "OBD2 Bluetooth";
    }

    @Override
    public boolean connect() throws InterruptedException {
        // Simulate Bluetooth pairing and handshake
        Thread.sleep(500);
        connected = Math.random() > 0.05; // 95% success
        return connected;
    }

    @Override
    public void disconnect() {
        connected = false;
    }

    @Override
    public ScannerData readBasicData() throws InterruptedException {
        if (!connected) {
            throw new IllegalStateException("Bluetooth scanner is not connected.");
        }
        Thread.sleep(500);

        ScannerData data = new ScannerData();
        // 11.5V to 14.4V
        data.setBatteryVoltage(11.5 + (14.4 - 11.5) * Math.random());
        // Idle to mid-range rpm
        data.setEngineRpm(700 + (int) ((2500 - 700) * Math.random()));
        // 80°C to 105°C
        data.setCoolantTemperatureC(80 + (int) ((105 - 80) * Math.random()));

        // Random simple trouble code set
        if (Math.random() > 0.7) {
            List<String> codes = DiagnosticCodeTranslator.parseRawHexToCodes("0xP0135|0xP0171");
            data.addAllTroubleCodes(codes);
        }
        return data;
    }

    @Override
    public ScannerData readAdvancedData() throws InterruptedException {
        if (!connected) {
            throw new IllegalStateException("Bluetooth scanner is not connected.");
        }
        Thread.sleep(700);

        ScannerData data = readBasicData();
        // Advanced scan more likely to find additional codes
        if (Math.random() > 0.4) {
            List<String> extra = DiagnosticCodeTranslator.parseRawHexToCodes("0xP0420|0xP0300");
            data.addAllTroubleCodes(extra);
        }
        return data;
    }
}

