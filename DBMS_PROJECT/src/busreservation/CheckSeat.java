package busreservation;

import javax.swing.*;
import java.sql.*;

public class CheckSeat {

    public void checkSeatAvailability() {
        JTextField busIdField = new JTextField();
        Object[] message = {"Enter Bus ID:", busIdField};

        int option = JOptionPane.showConfirmDialog(null, message, "Check Seat Availability", JOptionPane.OK_CANCEL_OPTION);
        if(option != JOptionPane.OK_OPTION) return;

        int busId;
        try {
            busId = Integer.parseInt(busIdField.getText());
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Invalid Bus ID!");
            return;
        }

        try(Connection con = DBConnection.getConnection()) {
            PreparedStatement ps1 = con.prepareStatement("SELECT seat FROM bus WHERE bus_id=?");
            ps1.setInt(1, busId);
            ResultSet rs1 = ps1.executeQuery();

            if(rs1.next()) {
                int totalSeat = rs1.getInt("seat");

                PreparedStatement ps2 = con.prepareStatement("SELECT COUNT(*) AS booked FROM reservation WHERE bus_id=?");
                ps2.setInt(1, busId);
                ResultSet rs2 = ps2.executeQuery();

                int bookedSeat = 0;
                if(rs2.next()) bookedSeat = rs2.getInt("booked");

                int availableSeat = totalSeat - bookedSeat;

                JOptionPane.showMessageDialog(null,
                    "Bus ID: "+busId+"\nTotal Seats: "+totalSeat+
                    "\nBooked Seats: "+bookedSeat+"\nAvailable Seats: "+availableSeat
                );
            } else {
                JOptionPane.showMessageDialog(null, "No bus found with ID "+busId);
            }
        } catch(Exception e) {
            JOptionPane.showMessageDialog(null, "Error: "+e.getMessage());
        }
    }
}
