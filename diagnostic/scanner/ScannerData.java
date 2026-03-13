package diagnostic.scanner;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents structured sensor and diagnostic data returned by a ScannerProtocol.
 */
public class ScannerData {

    private double batteryVoltage; // volts
    private int engineRpm;
    private int coolantTemperatureC;
    private final List<String> troubleCodes = new ArrayList<>();

    public double getBatteryVoltage() {
        return batteryVoltage;
    }

    public void setBatteryVoltage(double batteryVoltage) {
        this.batteryVoltage = batteryVoltage;
    }

    public int getEngineRpm() {
        return engineRpm;
    }

    public void setEngineRpm(int engineRpm) {
        this.engineRpm = engineRpm;
    }

    public int getCoolantTemperatureC() {
        return coolantTemperatureC;
    }

    public void setCoolantTemperatureC(int coolantTemperatureC) {
        this.coolantTemperatureC = coolantTemperatureC;
    }

    public List<String> getTroubleCodes() {
        return troubleCodes;
    }

    public void addTroubleCode(String code) {
        if (code != null && !code.isEmpty()) {
            troubleCodes.add(code);
        }
    }

    public void addAllTroubleCodes(List<String> codes) {
        if (codes != null) {
            troubleCodes.addAll(codes);
        }
    }
}

