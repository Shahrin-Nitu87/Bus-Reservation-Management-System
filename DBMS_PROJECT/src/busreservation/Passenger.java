package busreservation;

import javax.swing.*;
import java.sql.*;

public class Passenger {

    public int addPassenger() {
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        String[] genders = {"Male", "Female", "Other"};
        JComboBox<String> genderBox = new JComboBox<>(genders);
        JTextField contactField = new JTextField();
        JTextField emailField = new JTextField();

        Object[] message = {
            "Name:", nameField,
            "Age:", ageField,
            "Gender:", genderBox,
            "Contact Number:", contactField,
            "Email:", emailField
        };

        int option = JOptionPane.showConfirmDialog(null, message, "Add Passenger", JOptionPane.OK_CANCEL_OPTION);
        int id = -1;
        if(option == JOptionPane.OK_OPTION) {
            try(Connection con = DBConnection.getConnection()) {
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO passenger(passenger_name, age, gender, contact_num, email) VALUES(?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS
                );
                ps.setString(1, nameField.getText());
                ps.setInt(2, Integer.parseInt(ageField.getText()));
                ps.setString(3, (String) genderBox.getSelectedItem());
                ps.setString(4, contactField.getText());
                ps.setString(5, emailField.getText());
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()) id = rs.getInt(1);
                JOptionPane.showMessageDialog(null, "Passenger Added! ID: " + id);
            } catch(Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
        return id;
    }
}
