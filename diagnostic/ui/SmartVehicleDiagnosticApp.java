package diagnostic.ui;

import diagnostic.routine.DeepAnalysisRoutine;
import diagnostic.routine.DiagnosticRoutine;
import diagnostic.routine.QuickScanRoutine;
import diagnostic.scanner.ECUAdapter;
import diagnostic.scanner.LegacyProprietaryECU;
import diagnostic.scanner.OBD2BluetoothScanner;
import diagnostic.scanner.ScannerProtocol;
import diagnostic.scanner.WifiOBDScanner;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import javax.swing.UIManager;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 * Main Swing application for the Smart Vehicle Diagnostic System.
 * All visible UI text is Spanish; code identifiers are English.
 */
public class SmartVehicleDiagnosticApp extends JFrame {

    private JComboBox<String> scannerCombo;
    private JComboBox<String> routineCombo;
    private JButton startButton;
    private JButton clearButton;
    private JTextArea outputArea;
    private JProgressBar progressBar;

    public SmartVehicleDiagnosticApp() {
        super("Sistema inteligente de diagnóstico de vehículos");
        initializeComponents();
        configureLayout();
        attachListeners();
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(new Dimension(800, 550));
        setLocationRelativeTo(null);
    }

    private void initializeComponents() {
        scannerCombo = new JComboBox<>(new String[] {
                "OBD2 Bluetooth",
                "OBD2 WiFi",
                "ECU propietario (adaptador)"
        });

        routineCombo = new JComboBox<>(new String[] {
                "Escaneo rápido",
                "Análisis profundo"
        });

        startButton = new JButton("Iniciar diagnóstico");
        startButton.setBackground(new Color(230, 230, 230));
        startButton.setForeground(Color.BLACK);
        startButton.setFocusPainted(false);

        clearButton = new JButton("Limpiar resultados");
        clearButton.setBackground(new Color(230, 230, 230));
        clearButton.setForeground(Color.BLACK);
        clearButton.setFocusPainted(false);

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);

        progressBar = new JProgressBar();
        progressBar.setStringPainted(true);
        progressBar.setString("Listo");
    }

    private void configureLayout() {
        JPanel controlPanel = new JPanel(new GridBagLayout());
        controlPanel.setBorder(BorderFactory.createTitledBorder("Configuración de diagnóstico"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        controlPanel.add(new JLabel("Tipo de escáner:"), gbc);

        gbc.gridx = 1;
        controlPanel.add(scannerCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        controlPanel.add(new JLabel("Tipo de rutina:"), gbc);

        gbc.gridx = 1;
        controlPanel.add(routineCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.EAST;
        gbc.insets = new Insets(10, 8, 6, 4);
        controlPanel.add(startButton, gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(10, 4, 6, 8);
        controlPanel.add(clearButton, gbc);

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Resultado del diagnóstico"));

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        bottomPanel.add(progressBar, BorderLayout.CENTER);

        setLayout(new BorderLayout(8, 8));
        add(controlPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
        getRootPane().setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
    }

    private void attachListeners() {
        startButton.addActionListener(e -> startDiagnostic());
        clearButton.addActionListener(e -> clearResults());
    }

    private void startDiagnostic() {
        startButton.setEnabled(false);
        scannerCombo.setEnabled(false);
        routineCombo.setEnabled(false);
        progressBar.setIndeterminate(true);
        progressBar.setString("Ejecutando diagnóstico...");

        outputArea.setText("");

        String scannerSelection = (String) scannerCombo.getSelectedItem();
        String routineSelection = (String) routineCombo.getSelectedItem();

        SwingWorker<String, String> worker = new SwingWorker<String, String>() {

            @Override
            protected String doInBackground() throws Exception {
                publish("Preparando rutina de diagnóstico...\n");

                ScannerProtocol scanner = createScanner(scannerSelection);
                DiagnosticRoutine routine = createRoutine(routineSelection, scanner);

                if (scanner == null || routine == null) {
                    return "ERROR: Configuración de diagnóstico no válida.\n";
                }

                // Simulate finding vehicle and starting communication
                Thread.sleep(800);
                publish("Vehículo detectado. Iniciando comunicación...\n\n");

                return routine.runRoutine();
            }

            @Override
            protected void process(java.util.List<String> chunks) {
                for (String chunk : chunks) {
                    outputArea.append(chunk);
                }
            }

            @Override
            protected void done() {
                try {
                    String result = get();
                    outputArea.append(result);
                } catch (Exception ex) {
                    outputArea.append("ERROR inesperado durante el diagnóstico: " + ex.getMessage() + "\n");
                } finally {
                    progressBar.setIndeterminate(false);
                    progressBar.setString("Completado");
                    startButton.setEnabled(true);
                    scannerCombo.setEnabled(true);
                    routineCombo.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    private void clearResults() {
        outputArea.setText("");
        progressBar.setIndeterminate(false);
        progressBar.setString("Listo");
    }

    private ScannerProtocol createScanner(String selection) {
        if (selection == null) {
            return null;
        }
        switch (selection) {
            case "OBD2 Bluetooth":
                return new OBD2BluetoothScanner();
            case "OBD2 WiFi":
                return new WifiOBDScanner();
            case "ECU propietario (adaptador)":
                return new ECUAdapter(new LegacyProprietaryECU());
            default:
                return null;
        }
    }

    private DiagnosticRoutine createRoutine(String selection, ScannerProtocol scanner) {
        if (selection == null) {
            return null;
        }
        switch (selection) {
            case "Escaneo rápido":
                return new QuickScanRoutine(scanner);
            case "Análisis profundo":
                return new DeepAnalysisRoutine(scanner);
            default:
                return null;
        }
    }

    public static void main(String[] args) {
        // Modern, system look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            SmartVehicleDiagnosticApp app = new SmartVehicleDiagnosticApp();
            app.setVisible(true);
            JOptionPane.showMessageDialog(
                    app,
                    "Bienvenido al sistema inteligente de diagnóstico de vehículos.",
                    "Bienvenida",
                    JOptionPane.INFORMATION_MESSAGE
            );
        });
    }
}

