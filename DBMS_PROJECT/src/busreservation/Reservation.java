
package busreservation;

import javax.swing.*;
import java.sql.*;

public class Reservation {
    Passenger passengerService = new Passenger();
    
    //check seat
    public void checkSeatAvailability(int busId, JTextArea outputArea) {
    try (Connection con = DBConnection.getConnection()) {
        PreparedStatement ps1 = con.prepareStatement("SELECT seat FROM bus WHERE bus_id=?");
        ps1.setInt(1, busId);
        ResultSet rs1 = ps1.executeQuery();

        if (rs1.next()) {
            int totalSeat = rs1.getInt("seat");

            PreparedStatement ps2 = con.prepareStatement(
                "SELECT COUNT(*) AS booked FROM reservation WHERE bus_id=?"
            );
            ps2.setInt(1, busId);
            ResultSet rs2 = ps2.executeQuery();
            int bookedSeat = 0;
            if (rs2.next()) bookedSeat = rs2.getInt("booked");

            outputArea.append("Bus ID: " + busId + "\n");
            outputArea.append("Total Seats: " + totalSeat + "\n");
            outputArea.append("Booked Seats: " + bookedSeat + "\n");
            outputArea.append("Available Seats: " + (totalSeat - bookedSeat) + "\n\n");
        } else {
            outputArea.append("No bus found with ID " + busId + "\n\n");
        }
    } catch(Exception e) {
        e.printStackTrace();
        outputArea.append("Error: " + e.getMessage() + "\n");
    }
}
    //book ticket
    public void bookTicket() {
        try {
            JTextField busIdField = new JTextField();
            Object[] busMessage = {"Bus ID:", busIdField};
            int option = JOptionPane.showConfirmDialog(null, busMessage, "Book Ticket", JOptionPane.OK_CANCEL_OPTION);
            if(option != JOptionPane.OK_OPTION) return;

            int busId = Integer.parseInt(busIdField.getText());

            try(Connection con = DBConnection.getConnection()) {
                PreparedStatement psBus = con.prepareStatement("SELECT bus_name FROM bus WHERE bus_id = ?");
                psBus.setInt(1, busId);
                ResultSet rsBus = psBus.executeQuery();
                if(!rsBus.next()) {
                    JOptionPane.showMessageDialog(null, "Invalid Bus ID!");
                    return;
                }
                String busName = rsBus.getString("bus_name");

                int passengerId = passengerService.addPassenger();
                if(passengerId == -1) return;
                
                String passengerName = "";
                PreparedStatement psPass = con.prepareStatement("SELECT passenger_name FROM passenger WHERE passenger_id=?");
                psPass.setInt(1, passengerId);
                ResultSet rsPass = psPass.executeQuery();
                if(rsPass.next()) {
                        passengerName = rsPass.getString("passenger_name");
                }

                JTextField seatField = new JTextField();
                JTextField travelDateField = new JTextField();
                Object[] resMessage = {"Seat Number:", seatField, "Travel Date (YYYY-MM-DD):", travelDateField};
                int resOption = JOptionPane.showConfirmDialog(null, resMessage, "Reservation Details", JOptionPane.OK_CANCEL_OPTION);
                if(resOption != JOptionPane.OK_OPTION) return;

                PreparedStatement psRes = con.prepareStatement(
                      "INSERT INTO reservation(bus_id, bus_name, passenger_id, passenger_name, seat_number, reservation_date, reservation_time, travel_date) VALUES(?,?,?,?,?,CURDATE(),CURTIME(),?)"
                );
                psRes.setInt(1, busId);
                psRes.setString(2, busName);
                psRes.setInt(3, passengerId);
                psRes.setString(4, passengerName);   
                psRes.setInt(5, Integer.parseInt(seatField.getText()));
                psRes.setString(6, travelDateField.getText());
                psRes.executeUpdate();

                JOptionPane.showMessageDialog(null, "Ticket Booked Successfully!");
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    //view reservation
    public void viewReservations(JTextArea outputArea) {
        try(Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM reservation");
            outputArea.setText("");
            while(rs.next()) {
                outputArea.append(
                    rs.getInt("reservation_id")+" - BusID:"+rs.getInt("bus_id")+" | Seat:"+rs.getInt("seat_number")+" | Date:"+rs.getDate("travel_date")+"\n"
                );
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Error: "+e.getMessage());
        }
    }
    // Cancel Reservation 
public void cancelReservation() {
    JTextField resIdField = new JTextField();
    Object[] message = {"Enter Reservation ID to Cancel:", resIdField};

    int option = JOptionPane.showConfirmDialog(null, message, "Cancel Reservation", JOptionPane.OK_CANCEL_OPTION);
    if(option != JOptionPane.OK_OPTION) return;

    try(Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement("DELETE FROM reservation WHERE reservation_id=?");
        ps.setInt(1, Integer.parseInt(resIdField.getText()));
        int rows = ps.executeUpdate();
        if(rows > 0) JOptionPane.showMessageDialog(null, "Reservation Cancelled!");
        else JOptionPane.showMessageDialog(null, "Reservation Not Found!");
    } catch(Exception e) {
        JOptionPane.showMessageDialog(null, "Error: "+e.getMessage());
    }
}

// Update Reservation 
public void updateReservation() {
    JTextField resIdField = new JTextField();
    JTextField seatField = new JTextField();
    JTextField dateField = new JTextField();

    Object[] message = {
        "Reservation ID to Update:", resIdField,
        "New Seat Number:", seatField,
        "New Travel Date (YYYY-MM-DD):", dateField
    };

    int option = JOptionPane.showConfirmDialog(null, message, "Update Reservation", JOptionPane.OK_CANCEL_OPTION);
    if(option != JOptionPane.OK_OPTION) return;

    try(Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement(
            "UPDATE reservation SET seat_number=?, travel_date=? WHERE reservation_id=?"
        );
        ps.setInt(1, Integer.parseInt(seatField.getText()));
        ps.setString(2, dateField.getText());
        ps.setInt(3, Integer.parseInt(resIdField.getText()));
        int rows = ps.executeUpdate();

        if(rows > 0) JOptionPane.showMessageDialog(null, "Reservation Updated!");
        else JOptionPane.showMessageDialog(null, "Reservation Not Found!");
    } catch(Exception e) {
        JOptionPane.showMessageDialog(null, "Error: "+e.getMessage());
    }
}

}
