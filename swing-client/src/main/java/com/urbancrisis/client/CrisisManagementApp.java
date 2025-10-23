package com.urbancrisis.client;

import com.formdev.flatlaf.FlatDarkLaf;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

public class CrisisManagementApp extends JFrame {
    private final ApiClient apiClient;
    private final DefaultTableModel tableModel;
    private final JTable incidentTable;
    private JLabel statusLabel;
    private JLabel statsLabel;

    public CrisisManagementApp() {
        this.apiClient = new ApiClient();
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(new FlatDarkLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        setTitle("Urban Crisis Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // Create table model
        String[] columns = {"ID", "Reporter", "Description", "Location", "Time", "Status", "Confidence"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        
        incidentTable = new JTable(tableModel);
        incidentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        incidentTable.setRowHeight(30);
        
        initializeUI();
        loadIncidents();
        
        // Auto-refresh every 30 seconds
        Timer refreshTimer = new Timer(30000, e -> loadIncidents());
        refreshTimer.start();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());

        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(220, 53, 69));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        
        JLabel titleLabel = new JLabel("🚨 Urban Crisis Management System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);
        
        statusLabel = new JLabel("● System Online");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setForeground(Color.GREEN);
        
        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(statusLabel, BorderLayout.EAST);

        // Control Panel
        JPanel controlPanel = new JPanel(new FlowLayout());
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton sosButton = new JButton("🚨 TRIGGER SOS ALERT");
        sosButton.setFont(new Font("Arial", Font.BOLD, 16));
        sosButton.setBackground(new Color(255, 193, 7));
        sosButton.setForeground(Color.BLACK);
        sosButton.setPreferredSize(new Dimension(200, 50));
        sosButton.addActionListener(this::triggerSOS);
        
        JButton refreshButton = new JButton("🔄 Refresh");
        refreshButton.setPreferredSize(new Dimension(100, 50));
        refreshButton.addActionListener(e -> loadIncidents());
        
        JButton reportButton = new JButton("📝 Report Incident");
        reportButton.setPreferredSize(new Dimension(150, 50));
        reportButton.addActionListener(this::showReportDialog);
        
        controlPanel.add(sosButton);
        controlPanel.add(Box.createHorizontalStrut(20));
        controlPanel.add(refreshButton);
        controlPanel.add(reportButton);

        // Stats Panel
        JPanel statsPanel = new JPanel(new FlowLayout());
        statsPanel.setBorder(BorderFactory.createTitledBorder("Statistics"));
        statsLabel = new JLabel("Loading statistics...");
        statsPanel.add(statsLabel);

        // Table Panel
        JScrollPane scrollPane = new JScrollPane(incidentTable);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Recent Incidents"));

        // Layout
        add(headerPanel, BorderLayout.NORTH);
        
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(controlPanel, BorderLayout.NORTH);
        centerPanel.add(statsPanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);
        
        add(scrollPane, BorderLayout.SOUTH);
    }

    private void triggerSOS(ActionEvent e) {
        JButton button = (JButton) e.getSource();
        button.setEnabled(false);
        button.setText("📡 Sending Alert...");
        
        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                // Simulate getting location (random coordinates for demo)
                Random random = new Random();
                double lat = 28.6139 + (random.nextDouble() - 0.5) * 0.1;
                double lng = 77.2090 + (random.nextDouble() - 0.5) * 0.1;
                
                Incident incident = new Incident();
                incident.setReporter("Desktop User");
                incident.setLatitude(lat);
                incident.setLongitude(lng);
                incident.setDescription("EMERGENCY: SOS Alert triggered from desktop application");
                
                apiClient.createIncident(incident);
                return null;
            }
            
            @Override
            protected void done() {
                try {
                    get();
                    JOptionPane.showMessageDialog(CrisisManagementApp.this,
                        "SOS Alert sent successfully!\nHelp is on the way!",
                        "Alert Sent", JOptionPane.INFORMATION_MESSAGE);
                    loadIncidents();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(CrisisManagementApp.this,
                        "Failed to send SOS alert: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    button.setEnabled(true);
                    button.setText("🚨 TRIGGER SOS ALERT");
                }
            }
        };
        worker.execute();
    }

    private void showReportDialog(ActionEvent e) {
        JDialog dialog = new JDialog(this, "Report Incident", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);
        
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        
        JTextField reporterField = new JTextField(20);
        JTextArea descriptionArea = new JTextArea(5, 20);
        JTextField latField = new JTextField("28.6139", 10);
        JTextField lngField = new JTextField("77.2090", 10);
        
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Reporter:"), gbc);
        gbc.gridx = 1;
        panel.add(reporterField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        panel.add(new JScrollPane(descriptionArea), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Latitude:"), gbc);
        gbc.gridx = 1;
        panel.add(latField, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Longitude:"), gbc);
        gbc.gridx = 1;
        panel.add(lngField, gbc);
        
        JButton submitButton = new JButton("Submit Report");
        submitButton.addActionListener(ev -> {
            try {
                Incident incident = new Incident();
                incident.setReporter(reporterField.getText().trim());
                incident.setDescription(descriptionArea.getText().trim());
                incident.setLatitude(Double.parseDouble(latField.getText()));
                incident.setLongitude(Double.parseDouble(lngField.getText()));
                
                apiClient.createIncident(incident);
                dialog.dispose();
                loadIncidents();
                JOptionPane.showMessageDialog(this, "Incident reported successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(dialog, "Error: " + ex.getMessage());
            }
        });
        
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        panel.add(submitButton, gbc);
        
        dialog.add(panel);
        dialog.setVisible(true);
    }

    private void loadIncidents() {
        SwingWorker<List<Incident>, Void> worker = new SwingWorker<List<Incident>, Void>() {
            @Override
            protected List<Incident> doInBackground() throws Exception {
                System.out.println("Loading incidents from API...");
                List<Incident> incidents = apiClient.getIncidents();
                System.out.println("Loaded " + incidents.size() + " incidents");
                return incidents;
            }
            
            @Override
            protected void done() {
                try {
                    List<Incident> incidents = get();
                    updateTable(incidents);
                    updateStats(incidents);
                    statusLabel.setText("● System Online - Last updated: " + 
                        java.time.LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));
                    statusLabel.setForeground(Color.GREEN);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    statusLabel.setText("● Connection Error: " + ex.getMessage());
                    statusLabel.setForeground(Color.RED);
                    JOptionPane.showMessageDialog(CrisisManagementApp.this, 
                        "Failed to load incidents: " + ex.getMessage(), 
                        "Connection Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private void updateTable(List<Incident> incidents) {
        tableModel.setRowCount(0);
        System.out.println("Updating table with " + incidents.size() + " incidents");
        
        for (Incident incident : incidents) {
            Object[] row = {
                incident.getId(),
                incident.getReporter() != null ? incident.getReporter() : "Anonymous",
                incident.getDescription(),
                String.format("%.4f, %.4f", incident.getLatitude(), incident.getLongitude()),
                incident.getReportedAt() != null ? 
                    incident.getReportedAt().toString().substring(0, 19).replace("T", " ") : "Unknown",
                incident.isVerified() ? "✅ Verified" : "⏳ Pending",
                String.format("%.0f%%", incident.getConfidence() * 100)
            };
            tableModel.addRow(row);
            System.out.println("Added incident: " + incident.getId() + " - " + incident.getDescription());
        }
        
        // Refresh the table display
        incidentTable.revalidate();
        incidentTable.repaint();
    }

    private void updateStats(List<Incident> incidents) {
        long activeCount = incidents.stream().filter(i -> !i.isVerified()).count();
        long verifiedCount = incidents.stream().filter(Incident::isVerified).count();
        
        statsLabel.setText(String.format(
            "📊 Total: %d | 🔴 Active: %d | ✅ Verified: %d | ⚡ Response Time: <5min",
            incidents.size(), activeCount, verifiedCount));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CrisisManagementApp().setVisible(true);
        });
    }
}