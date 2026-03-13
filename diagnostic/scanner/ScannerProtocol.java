package diagnostic.scanner;

/**
 * Implementation side of the Bridge.
 * Abstraction side (DiagnosticRoutine) can work with any scanner implementing this interface.
 */
public interface ScannerProtocol {

    String getName();

    /**
     * Connects to the scanner. Returns true if successful.
     */
    boolean connect() throws InterruptedException;

    /**
     * Disconnects from the scanner.
     */
    void disconnect();

    /**
     * Reads basic data for quick scan routines.
     */
    ScannerData readBasicData() throws InterruptedException;

    /**
     * Reads advanced data for deep analysis routines.
     */
    ScannerData readAdvancedData() throws InterruptedException;
}

