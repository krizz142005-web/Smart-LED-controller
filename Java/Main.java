
import com.fazecast.jSerialComm.SerialPort;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;

public class Main {

    private static SerialPort arduino;
    private static JLabel statusLabel;
    private static JTextArea messageArea;
    private static JComboBox<String> portList;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Main::createWindow);
    }

    private static void createWindow() {
        JFrame frame = new JFrame("Smart LED Controller");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel(
                "SMART LED CONTROLLER",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 22));

        statusLabel = new JLabel(
                "Status: Not Connected",
                SwingConstants.CENTER
        );

        messageArea = new JTextArea(10, 35);
        messageArea.setEditable(false);

        portList = new JComboBox<>();
        refreshPorts();

        JButton refreshButton = new JButton("Refresh Ports");
        JButton connectButton = new JButton("Connect Arduino");
        JButton onButton = new JButton("LED ON");
        JButton offButton = new JButton("LED OFF");

        JPanel topPanel = new JPanel();
        topPanel.add(portList);
        topPanel.add(refreshButton);
        topPanel.add(connectButton);

        JPanel controlPanel = new JPanel();
        controlPanel.add(onButton);
        controlPanel.add(offButton);

        refreshButton.addActionListener(e -> refreshPorts());
        connectButton.addActionListener(e -> connectArduino());
        onButton.addActionListener(e -> sendCommand("ON"));
        offButton.addActionListener(e -> sendCommand("OFF"));

        JPanel centerPanel = new JPanel(new BorderLayout(5, 5));
        centerPanel.add(controlPanel, BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(messageArea),
                BorderLayout.CENTER);

        panel.add(title, BorderLayout.NORTH);
        panel.add(topPanel, BorderLayout.CENTER);
        panel.add(centerPanel, BorderLayout.SOUTH);

        frame.add(panel, BorderLayout.CENTER);
        frame.add(statusLabel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private static void refreshPorts() {
        portList.removeAllItems();

        for (SerialPort port : SerialPort.getCommPorts()) {
            portList.addItem(port.getSystemPortName());
        }

        if (portList.getItemCount() == 0) {
            messageArea.append("No serial ports found.\n");
        }
    }

    private static void connectArduino() {
        if (portList.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(
                    null, "Please select an Arduino COM port."
            );
            return;
        }

        String selectedPort = portList.getSelectedItem().toString();

        arduino = SerialPort.getCommPort(selectedPort);
        arduino.setBaudRate(9600);
        arduino.setComPortTimeouts(
                SerialPort.TIMEOUT_READ_SEMI_BLOCKING, 1000, 0
        );

        if (arduino.openPort()) {
            statusLabel.setText("Status: Connected to " + selectedPort);
            messageArea.append("Arduino connected successfully.\n");

            Thread readerThread = new Thread(() -> {
                try {
                    BufferedReader reader = new BufferedReader(
                            new InputStreamReader(arduino.getInputStream())
                    );

                    while (arduino.isOpen()) {
                        String message = reader.readLine();

                        if (message != null) {
                            SwingUtilities.invokeLater(() ->
                                    messageArea.append(message + "\n")
                            );
                        }
                    }
                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() ->
                            messageArea.append("Serial reading stopped.\n")
                    );
                }
            });

            readerThread.setDaemon(true);
            readerThread.start();

        } else {
            statusLabel.setText("Status: Connection Failed");
            messageArea.append("Could not connect to Arduino.\n");
        }
    }

    private static void sendCommand(String command) {
        if (arduino == null || !arduino.isOpen()) {
            JOptionPane.showMessageDialog(
                    null, "Connect Arduino first."
            );
            return;
        }

        try {
            OutputStream output = arduino.getOutputStream();
            output.write((command + "\n").getBytes());
            output.flush();

            messageArea.append("Sent command: " + command + "\n");

        } catch (Exception ex) {
            messageArea.append("Error sending command.\n");
        }
    }
}
