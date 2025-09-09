package busreservation;

import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class Main extends JFrame {

    private Bus busService = new Bus();
    private Reservation resService = new Reservation();
    private CheckSeat seatService = new CheckSeat();
    private JTextArea outputArea = new JTextArea(25, 70);

    public Main() {
        setTitle("Bus Reservation System");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        JPanel buttonPanel = new JPanel(new GridLayout(11, 1, 10, 10));
        JButton addBusBtn = new JButton("Add Bus");
        JButton removeBusBtn = new JButton("Remove Bus");
        JButton viewBusBtn = new JButton("View All Buses");
        JButton searchBusBtn = new JButton("Search Bus");
        JButton updateBusBtn = new JButton("Update Bus");
        JButton bookTicketBtn = new JButton("Book Ticket");
        JButton viewResBtn = new JButton("View Reservations");
        JButton cancelResBtn = new JButton("Cancel Reservation");
        JButton updateResBtn = new JButton("Update Reservation");
        JButton checkSeatBtn = new JButton("Check Seat Availability");
        JButton exitBtn = new JButton("Exit");

        buttonPanel.add(addBusBtn);
        buttonPanel.add(removeBusBtn);
        buttonPanel.add(viewBusBtn);
        buttonPanel.add(searchBusBtn);
        buttonPanel.add(updateBusBtn);
        buttonPanel.add(bookTicketBtn);
        buttonPanel.add(viewResBtn);
        buttonPanel.add(cancelResBtn);
        buttonPanel.add(updateResBtn);
        buttonPanel.add(checkSeatBtn);
        buttonPanel.add(exitBtn);

        
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 12)); // Monospaced for alignment
        JScrollPane scrollPane = new JScrollPane(outputArea);

        add(buttonPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);

       
        addBusBtn.addActionListener(e -> busService.addBus());

        removeBusBtn.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter Bus ID to Remove:");
            if(idStr != null && !idStr.trim().isEmpty()) {
                int busId = -1;
                try { busId = Integer.parseInt(idStr.trim()); } 
                catch(NumberFormatException nfe) { 
                    JOptionPane.showMessageDialog(this, "Invalid Bus ID!"); 
                    return; 
                }

                try (Connection con = DBConnection.getConnection();
                     PreparedStatement ps = con.prepareStatement("DELETE FROM bus WHERE bus_id=?")) {

                    ps.setInt(1, busId);
                    int rows = ps.executeUpdate();
                    JOptionPane.showMessageDialog(this, rows > 0 ? "Bus Removed!" : "Bus Not Found!");
                } catch(Exception ex) { 
                    JOptionPane.showMessageDialog(this, "Error: "+ex.getMessage()); 
                    ex.printStackTrace(); 
                }
            }
        });

        viewBusBtn.addActionListener(e -> viewBuses());
        searchBusBtn.addActionListener(e -> busService.searchBus(outputArea));
        updateBusBtn.addActionListener(e -> busService.updateBus());
        bookTicketBtn.addActionListener(e -> resService.bookTicket());
        viewResBtn.addActionListener(e -> viewReservations());
        cancelResBtn.addActionListener(e -> resService.cancelReservation());
        updateResBtn.addActionListener(e -> resService.updateReservation());
        checkSeatBtn.addActionListener(e -> seatService.checkSeatAvailability());
        exitBtn.addActionListener(e -> System.exit(0));
    }

   
    private void viewBuses() {
        outputArea.setText(""); // clear previous
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM bus")) {

            outputArea.append(String.format("%-5s %-15s %-15s %-15s %-6s %-8s\n", 
                "ID", "Bus Name", "Source", "Destination", "Seat", "Time"));
            outputArea.append("--------------------------------------------------------------\n");

            while(rs.next()) {
                outputArea.append(String.format("%-5d %-15s %-15s %-15s %-6d %-8s\n",
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getString("source"),
                    rs.getString("destination"),
                    rs.getInt("seat"),
                    rs.getString("starting_time")
                ));
            }

        } catch(Exception e) {
            outputArea.append("Error: "+e.getMessage());
            e.printStackTrace();
        }
    }

   
    private void viewReservations() {
        outputArea.setText(""); // clear previous
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM reservation")) {

            outputArea.append(String.format("%-5s %-5s %-15s %-5s %-15s %-6s %-12s %-8s %-12s\n",
                "ResID", "BusID", "Bus Name", "PID", "Passenger", "Seat", "Res Date", "Res Time", "Travel Date"));
            outputArea.append("-------------------------------------------------------------------------------------------------\n");

            while(rs.next()) {
                outputArea.append(String.format("%-5d %-5d %-15s %-5d %-15s %-6d %-12s %-8s %-12s\n",
                    rs.getInt("reservation_id"),
                    rs.getInt("bus_id"),
                    rs.getString("bus_name"),
                    rs.getInt("passenger_id"),
                    rs.getString("passenger_name"),
                    rs.getInt("seat_number"),
                    rs.getDate("reservation_date"),
                    rs.getTime("reservation_time"),
                    rs.getDate("travel_date")
                ));
            }

        } catch(Exception e) {
            outputArea.append("Error: "+e.getMessage());
            e.printStackTrace();
        }
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main gui = new Main();
            gui.setVisible(true);
        });
    }
}
