package diagnostic.scanner;

/**
 * Simulates an old proprietary ECU with an incompatible API.
 * This class will be adapted via the Adapter pattern.
 */
public class LegacyProprietaryECU {

    private boolean channelOpen = false;

    public boolean legacyOpenChannel() throws InterruptedException {
        // Simulate slow legacy handshake
        Thread.sleep(800);
        channelOpen = Math.random() > 0.1; // 90% success
        return channelOpen;
    }

    public void legacyCloseChannel() {
        channelOpen = false;
    }

    /**
     * Returns raw hex-like data representing trouble codes.
     * Example: "0xP0135|0xP0420|0xP0300"
     */
    public String fetchRawHexData() throws InterruptedException {
        if (!channelOpen) {
            throw new IllegalStateException("Legacy channel is not open.");
        }
        Thread.sleep(600);

        // Randomly decide how many codes to generate
        int count = (int) (Math.random() * 3); // 0-2 codes
        if (count == 0) {
            return "";
        }

        String[] possible = new String[] { "0xP0135", "0xP0420", "0xP0300", "0xP0171" };
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                builder.append("|");
            }
            String code = possible[(int) (Math.random() * possible.length)];
            builder.append(code);
        }
        return builder.toString();
    }

    /**
     * Legacy method to ping a specific hardware pin.
     */
    public boolean pingLegacyPin(int pinNumber) throws InterruptedException {
        if (!channelOpen) {
            throw new IllegalStateException("Legacy channel is not open.");
        }
        Thread.sleep(300);
        // Simulate that pin 7 is sometimes flaky
        if (pinNumber == 7) {
            return Math.random() > 0.3;
        }
        return true;
    }

    public double readLegacyVoltage() throws InterruptedException {
        if (!channelOpen) {
            throw new IllegalStateException("Legacy channel is not open.");
        }
        Thread.sleep(300);
        // 11.5V to 14.4V
        return 11.5 + (14.4 - 11.5) * Math.random();
    }

    public int readLegacyRpm() throws InterruptedException {
        if (!channelOpen) {
            throw new IllegalStateException("Legacy channel is not open.");
        }
        Thread.sleep(300);
        // Idle ~700 up to 3000
        int min = 650;
        int max = 3000;
        return min + (int) ((max - min) * Math.random());
    }

    public int readLegacyCoolantTempC() throws InterruptedException {
        if (!channelOpen) {
            throw new IllegalStateException("Legacy channel is not open.");
        }
        Thread.sleep(300);
        // 70°C to 110°C
        int min = 70;
        int max = 110;
        return min + (int) ((max - min) * Math.random());
    }
}

