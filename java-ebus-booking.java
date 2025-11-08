import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class EBusBookingSystem extends JFrame {
    // Data models
    private String selectedBus = null;
    private String selectedRoute = null;
    private String selectedSeat = null;
    
    // Components
    private JPanel mainPanel;
    private CardLayout cardLayout;
    
    // Bus options
    private String[] buses = {"Express Liner - AC Deluxe", "City Cruiser - Standard", "Comfort Plus - Semi-Deluxe"};
    
    // Route options
    private String[][] routes = {
        {"Route 1", "Metro Station A → Airport", "₱250"},
        {"Route 2", "Central Plaza → Beach Resort", "₱350"},
        {"Route 3", "Downtown → Tech Park", "₱180"}
    };
    
    public EBusBookingSystem() {
        setTitle("E-Bus Booking System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        // Create all panels
        mainPanel.add(createStartPanel(), "START");
        mainPanel.add(createBusSelectionPanel(), "SELECT_BUS");
        mainPanel.add(createRouteSelectionPanel(), "SELECT_ROUTE");
        mainPanel.add(createSeatSelectionPanel(), "SELECT_SEAT");
        mainPanel.add(createConfirmationPanel(), "CONFIRM");
        mainPanel.add(createPaymentPanel(), "PAYMENT");
        mainPanel.add(createSuccessPanel(), "SUCCESS");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "START");
    }
    
    // Start Panel
    private JPanel createStartPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("E-Bus Booking System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(new Color(25, 25, 112));
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(titleLabel, gbc);
        
        JLabel subtitleLabel = new JLabel("Book your journey in just a few simple steps");
        subtitleLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitleLabel.setForeground(Color.GRAY);
        gbc.gridy = 1;
        panel.add(subtitleLabel, gbc);
        
        JButton startButton = new JButton("Start Booking Process");
        startButton.setFont(new Font("Arial", Font.BOLD, 18));
        startButton.setPreferredSize(new Dimension(300, 50));
        startButton.setBackground(new Color(70, 130, 180));
        startButton.setForeground(Color.WHITE);
        startButton.setFocusPainted(false);
        startButton.addActionListener(e -> cardLayout.show(mainPanel, "SELECT_BUS"));
        gbc.gridy = 2;
        panel.add(startButton, gbc);
        
        return panel;
    }
    
    // Bus Selection Panel
    private JPanel createBusSelectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Select Bus");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JPanel busPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        busPanel.setBackground(Color.WHITE);
        
        for (String bus : buses) {
            JButton busButton = new JButton(bus);
            busButton.setFont(new Font("Arial", Font.PLAIN, 16));
            busButton.setPreferredSize(new Dimension(0, 80));
            busButton.setBackground(new Color(240, 248, 255));
            busButton.setFocusPainted(false);
            busButton.addActionListener(e -> {
                selectedBus = bus;
                cardLayout.show(mainPanel, "SELECT_ROUTE");
            });
            busPanel.add(busButton);
        }
        
        panel.add(busPanel, BorderLayout.CENTER);
        
        JButton cancelButton = new JButton("Cancel & Go Back");
        cancelButton.addActionListener(e -> {
            resetBooking();
            cardLayout.show(mainPanel, "START");
        });
        panel.add(cancelButton, BorderLayout.SOUTH);
        
        return panel;
    }
    
    // Route Selection Panel
    private JPanel createRouteSelectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("Choose Route");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        
        JLabel busInfoLabel = new JLabel("Selected Bus: " + (selectedBus != null ? selectedBus : ""));
        busInfoLabel.setFont(new Font("Arial", Font.ITALIC, 14));
        busInfoLabel.setForeground(new Color(70, 130, 180));
        busInfoLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        headerPanel.add(busInfoLabel, BorderLayout.SOUTH);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        JPanel routePanel = new JPanel(new GridLayout(3, 1, 10, 10));
        routePanel.setBackground(Color.WHITE);
        
        for (String[] route : routes) {
            JPanel routeItem = new JPanel(new BorderLayout());
            routeItem.setBackground(new Color(240, 248, 255));
            routeItem.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
            routeItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
            
            JPanel infoPanel = new JPanel(new GridLayout(2, 1));
            infoPanel.setBackground(new Color(240, 248, 255));
            JLabel nameLabel = new JLabel("  " + route[0]);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 18));
            JLabel pathLabel = new JLabel("  " + route[1]);
            pathLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            infoPanel.add(nameLabel);
            infoPanel.add(pathLabel);
            
            JLabel priceLabel = new JLabel(route[2] + "  ");
            priceLabel.setFont(new Font("Arial", Font.BOLD, 20));
            priceLabel.setForeground(new Color(70, 130, 180));
            priceLabel.setHorizontalAlignment(SwingConstants.RIGHT);
            
            routeItem.add(infoPanel, BorderLayout.CENTER);
            routeItem.add(priceLabel, BorderLayout.EAST);
            
            routeItem.addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    selectedRoute = route[0] + " - " + route[1] + " - " + route[2];
                    cardLayout.show(mainPanel, "SELECT_SEAT");
                }
                public void mouseEntered(MouseEvent e) {
                    routeItem.setBackground(new Color(220, 238, 255));
                    infoPanel.setBackground(new Color(220, 238, 255));
                }
                public void mouseExited(MouseEvent e) {
                    routeItem.setBackground(new Color(240, 248, 255));
                    infoPanel.setBackground(new Color(240, 248, 255));
                }
            });
            
            routePanel.add(routeItem);
        }
        
        panel.add(routePanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(Color.WHITE);
        JButton changeBusButton = new JButton("← Change Bus");
        changeBusButton.addActionListener(e -> {
            selectedRoute = null;
            selectedSeat = null;
            cardLayout.show(mainPanel, "SELECT_BUS");
        });
        JButton cancelButton = new JButton("Cancel All");
        cancelButton.setForeground(Color.RED);
        cancelButton.addActionListener(e -> {
            resetBooking();
            cardLayout.show(mainPanel, "START");
        });
        buttonPanel.add(changeBusButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    // Seat Selection Panel
    private JPanel createSeatSelectionPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(Color.WHITE);
        
        JLabel titleLabel = new JLabel("Select Your Seat");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        headerPanel.add(titleLabel, BorderLayout.NORTH);
        
        JLabel routeInfoLabel = new JLabel("Bus: " + (selectedBus != null ? selectedBus : "") + " | Route: " + (selectedRoute != null ? selectedRoute : ""));
        routeInfoLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        routeInfoLabel.setForeground(new Color(70, 130, 180));
        routeInfoLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        headerPanel.add(routeInfoLabel, BorderLayout.SOUTH);
        
        panel.add(headerPanel, BorderLayout.NORTH);
        
        JPanel seatPanel = new JPanel(new GridLayout(10, 4, 5, 5));
        seatPanel.setBackground(Color.WHITE);
        
        for (int i = 0; i < 40; i++) {
            String seatNumber = String.valueOf((char)('A' + i / 4)) + (i % 4 + 1);
            JButton seatButton = new JButton(seatNumber);
            seatButton.setFont(new Font("Arial", Font.BOLD, 14));
            seatButton.setFocusPainted(false);
            
            boolean isAvailable = Math.random() > 0.3;
            if (isAvailable) {
                seatButton.setBackground(new Color(144, 238, 144));
                seatButton.addActionListener(e -> {
                    selectedSeat = seatNumber;
                    cardLayout.show(mainPanel, "CONFIRM");
                });
            } else {
                seatButton.setBackground(Color.LIGHT_GRAY);
                seatButton.setEnabled(false);
            }
            
            seatPanel.add(seatButton);
        }
        
        panel.add(new JScrollPane(seatPanel), BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(Color.WHITE);
        JButton changeRouteButton = new JButton("← Change Route");
        changeRouteButton.addActionListener(e -> {
            selectedSeat = null;
            cardLayout.show(mainPanel, "SELECT_ROUTE");
        });
        JButton cancelButton = new JButton("Cancel All");
        cancelButton.setForeground(Color.RED);
        cancelButton.addActionListener(e -> {
            resetBooking();
            cardLayout.show(mainPanel, "START");
        });
        buttonPanel.add(changeRouteButton);
        buttonPanel.add(cancelButton);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    // Confirmation Panel
    private JPanel createConfirmationPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel titleLabel = new JLabel("Confirm All Inputs");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        panel.add(titleLabel, BorderLayout.NORTH);
        
        JPanel detailsPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        detailsPanel.setBackground(Color.WHITE);
        
        JTextArea busArea = new JTextArea("Bus: " + (selectedBus != null ? selectedBus : ""));
        busArea.setEditable(false);
        busArea.setBackground(new Color(240, 248, 255));
        busArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        busArea.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JTextArea routeArea = new JTextArea("Route: " + (selectedRoute != null ? selectedRoute : ""));
        routeArea.setEditable(false);
        routeArea.setBackground(new Color(240, 248, 255));
        routeArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        routeArea.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JTextArea seatArea = new JTextArea("Seat: " + (selectedSeat != null ? selectedSeat : ""));
        seatArea.setEditable(false);
        seatArea.setBackground(new Color(240, 248, 255));
        seatArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        seatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        
        detailsPanel.add(busArea);
        detailsPanel.add(routeArea);
        detailsPanel.add(seatArea);
        
        panel.add(detailsPanel, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        buttonPanel.setBackground(Color.WHITE);
        
        JButton confirmButton = new JButton("Confirm & Make Payment");
        confirmButton.setBackground(new Color(70, 130, 180));
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setFont(new Font("Arial", Font.BOLD, 16));
        confirmButton.addActionListener(e -> cardLayout.show(mainPanel, "PAYMENT"));
        
        JButton modifyBusButton = new JButton("Modify Bus");
        modifyBusButton.addActionListener(e -> cardLayout.show(mainPanel, "SELECT_BUS"));
        
        JButton modifyRouteButton = new JButton("Modify Route");
        modifyRouteButton.addActionListener(e -> cardLayout.show(mainPanel, "SELECT_ROUTE"));
        
        JButton modifySeatButton = new JButton("Modify Seat");
        modifySeatButton.addActionListener(e -> cardLayout.show(mainPanel, "SELECT_SEAT"));
        
        buttonPanel.add(confirmButton);
        buttonPanel.add(modifyBusButton);
        buttonPanel.add(modifyRouteButton);
        buttonPanel.add(modifySeatButton);
        
        panel.add(buttonPanel, BorderLayout.SOUTH);
        
        return panel;
    }
    
    // Payment Panel
    private JPanel createPaymentPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel titleLabel = new JLabel("Make Payment");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);
        
        JLabel infoLabel = new JLabel("Processing payment simulation...");
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1;
        panel.add(infoLabel, gbc);
        
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        
        JButton successButton = new JButton("Simulate Successful Payment");
        successButton.setBackground(new Color(144, 238, 144));
        successButton.setFont(new Font("Arial", Font.BOLD, 14));
        successButton.addActionListener(e -> cardLayout.show(mainPanel, "SUCCESS"));
        panel.add(successButton, gbc);
        
        gbc.gridx = 1;
        JButton failButton = new JButton("Simulate Payment Failure");
        failButton.setBackground(new Color(255, 182, 193));
        failButton.setFont(new Font("Arial", Font.BOLD, 14));
        failButton.addActionListener(e -> {
            int retry = JOptionPane.showConfirmDialog(panel, 
                "Payment Failed! Would you like to retry?", 
                "Payment Failed", 
                JOptionPane.YES_NO_OPTION);
            if (retry == JOptionPane.YES_OPTION) {
                // Stay on payment page
            } else {
                resetBooking();
                cardLayout.show(mainPanel, "START");
            }
        });
        panel.add(failButton, gbc);
        
        return panel;
    }
    
    // Success Panel
    private JPanel createSuccessPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 255, 240));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        
        JLabel titleLabel = new JLabel("✓ Booking Successful!");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(new Color(34, 139, 34));
        gbc.gridx = 0;
        gbc.gridy = 0;
        panel.add(titleLabel, gbc);
        
        JLabel messageLabel = new JLabel("Your ticket has been booked successfully");
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        gbc.gridy = 1;
        panel.add(messageLabel, gbc);
        
        JButton printButton = new JButton("Print Ticket");
        printButton.setFont(new Font("Arial", Font.BOLD, 16));
        printButton.setPreferredSize(new Dimension(200, 40));
        printButton.setBackground(new Color(70, 130, 180));
        printButton.setForeground(Color.WHITE);
        printButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(panel, 
                "Ticket Details:\n" +
                "Bus: " + selectedBus + "\n" +
                "Route: " + selectedRoute + "\n" +
                "Seat: " + selectedSeat + "\n\n" +
                "Thank you for booking with us!",
                "Print Ticket",
                JOptionPane.INFORMATION_MESSAGE);
            resetBooking();
            cardLayout.show(mainPanel, "START");
        });
        gbc.gridy = 2;
        panel.add(printButton, gbc);
        
        JButton newBookingButton = new JButton("Make New Booking");
        newBookingButton.addActionListener(e -> {
            resetBooking();
            cardLayout.show(mainPanel, "START");
        });
        gbc.gridy = 3;
        panel.add(newBookingButton, gbc);
        
        return panel;
    }
    
    private void resetBooking() {
        selectedBus = null;
        selectedRoute = null;
        selectedSeat = null;
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EBusBookingSystem frame = new EBusBookingSystem();
            frame.setVisible(true);
        });
    }
}