package busreservation;

import javax.swing.*;
import java.sql.*;

public class Bus {

    // Add Bus 
    public void addBus() {
        JTextField nameField = new JTextField();
        JTextField sourceField = new JTextField();
        JTextField destField = new JTextField();
        JTextField seatField = new JTextField();
        JTextField timeField = new JTextField();
        JTextField placeField = new JTextField();

        Object[] message = {
            "Bus Name:", nameField,
            "Source:", sourceField,
            "Destination:", destField,
            "Seat:", seatField,
            "Starting Time:", timeField,
            "Starting Place:", placeField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add Bus", JOptionPane.OK_CANCEL_OPTION);
        if(option == JOptionPane.OK_OPTION) {
            try(Connection con = DBConnection.getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bus(bus_name, source, destination, seat, starting_time, starting_place) VALUES(?,?,?,?,?,?)"
                );
                ps.setString(1, nameField.getText());
                ps.setString(2, sourceField.getText());
                ps.setString(3, destField.getText());
                ps.setInt(4, Integer.parseInt(seatField.getText()));
                ps.setString(5, timeField.getText());
                ps.setString(6, placeField.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(null, "Bus Added Successfully!");
            } catch(Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }

    
    // Update Bus 
public void updateBus() {
    JTextField idField = new JTextField();
    JTextField timeField = new JTextField();
    Object[] message = {"Bus ID to Update:", idField, "New Starting Time:", timeField};

    int option = JOptionPane.showConfirmDialog(null, message, "Update Bus", JOptionPane.OK_CANCEL_OPTION);
    if(option != JOptionPane.OK_OPTION) return;

    try(Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement("UPDATE bus SET starting_time = ? WHERE bus_id = ?");
        ps.setString(1, timeField.getText());
        ps.setInt(2, Integer.parseInt(idField.getText()));
        int rows = ps.executeUpdate();
        if(rows > 0) JOptionPane.showMessageDialog(null, "Bus Time Updated Successfully!");
        else JOptionPane.showMessageDialog(null, "Bus Not Found!");
    } catch(Exception e) {
        JOptionPane.showMessageDialog(null, "Error: "+e.getMessage());
    }
}

// Search Bus 
public void searchBus(JTextArea outputArea) {
    JTextField sourceField = new JTextField();
    JTextField destField = new JTextField();
    Object[] message = {"Source:", sourceField, "Destination:", destField};

    int option = JOptionPane.showConfirmDialog(null, message, "Search Bus", JOptionPane.OK_CANCEL_OPTION);
    if(option != JOptionPane.OK_OPTION) return;

    try(Connection con = DBConnection.getConnection()) {
        PreparedStatement ps = con.prepareStatement("SELECT * FROM bus WHERE source = ? AND destination = ?");
        ps.setString(1, sourceField.getText());
        ps.setString(2, destField.getText());
        ResultSet rs = ps.executeQuery();

        outputArea.setText("");
        while(rs.next()) {
            outputArea.append(
                rs.getInt("bus_id")+" - "+rs.getString("bus_name")+" | "
                +rs.getString("source")+" -> "+rs.getString("destination")+
                " | Seat: "+rs.getInt("seat")+" | Time: "+rs.getString("starting_time")+"\n"
            );
        }
    } catch(Exception e) {
        JOptionPane.showMessageDialog(null, "Error: "+e.getMessage());
    }
}

    
}

