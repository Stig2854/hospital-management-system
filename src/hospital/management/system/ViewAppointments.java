package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ViewAppointments extends JFrame {

    JTable table;

    public ViewAppointments() {
        setTitle("Doctor's appointment list");

        setBounds(300, 150, 800, 400);
        setLayout(null);
        getContentPane().setBackground(new Color(255, 255, 255));

        JLabel title = new JLabel("Records of patients to the doctor");
        title.setFont(new Font("Tahoma", Font.BOLD, 20));
        title.setBounds(260, 10, 350, 30);
        add(title);

        table = new JTable();
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 60, 750, 250);
        add(scroll);

        JButton back = new JButton("Back");
        back.setBounds(340, 320, 100, 30);
        add(back);

        back.addActionListener(e -> setVisible(false));

        showAppointments();

        setVisible(true);
    }

    private void showAppointments() {
        try {
            Conn c = new Conn();
            String query = "SELECT id_type AS 'Type ID', number AS 'Number ID', patient_name AS 'Patient', doctor_name AS 'Doctor', department AS 'Department', date AS 'Date', time AS 'Time', phone AS 'Phone' FROM appointment";
            ResultSet rs = c.statement.executeQuery(query);
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error loading records: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new ViewAppointments();
    }
}

