package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Appointment extends JFrame implements ActionListener {

    Choice idTypeChoice;
    JTextField numberField, patientNameField, doctorNameField, departmentField, timeField, dateField, phoneField;
    JButton submitButton, backButton;

    Appointment() {
        setTitle("Online appointment with a doctor");
        setSize(600, 500);
        setLocation(400, 200);
        setLayout(null);

        JLabel heading = new JLabel("Online appointment with a doctor");
        heading.setBounds(200, 20, 300, 30);
        heading.setFont(new Font("Tahoma", Font.BOLD, 18));
        add(heading);


        JLabel idTypeLabel = new JLabel("Тип документу:");
        idTypeLabel.setBounds(50, 80, 150, 25);
        add(idTypeLabel);

        idTypeChoice = new Choice();
        idTypeChoice.add("Birth certificate");
        idTypeChoice.add("Voter ID");
        idTypeChoice.add("Driving license");
        idTypeChoice.setBounds(250, 80, 200, 25);
        add(idTypeChoice);


        JLabel numberLabel = new JLabel("ID Number:");
        numberLabel.setBounds(50, 120, 150, 25);
        add(numberLabel);

        numberField = new JTextField();
        numberField.setBounds(250, 120, 200, 25);
        add(numberField);


        JLabel patientLabel = new JLabel("Patient Name:");
        patientLabel.setBounds(50, 160, 150, 25);
        add(patientLabel);

        patientNameField = new JTextField();
        patientNameField.setBounds(250, 160, 200, 25);
        add(patientNameField);


        JLabel doctorLabel = new JLabel("Doctor Name:");
        doctorLabel.setBounds(50, 200, 150, 25);
        add(doctorLabel);

        doctorNameField = new JTextField();
        doctorNameField.setBounds(250, 200, 200, 25);
        add(doctorNameField);


        JLabel departmentLabel = new JLabel("Department:");
        departmentLabel.setBounds(50, 240, 150, 25);
        add(departmentLabel);

        departmentField = new JTextField();
        departmentField.setBounds(250, 240, 200, 25);
        add(departmentField);


        JLabel timeLabel = new JLabel("Time:");
        timeLabel.setBounds(50, 280, 150, 25);
        add(timeLabel);

        timeField = new JTextField();
        timeField.setBounds(250, 280, 200, 25);
        add(timeField);


        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(50, 320, 150, 25);
        add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(250, 320, 200, 25);
        add(dateField);


        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(50, 360, 150, 25);
        add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setBounds(250, 360, 200, 25);
        add(phoneField);


        submitButton = new JButton("Submit ");
        submitButton.setBounds(150, 410, 120, 30);
        submitButton.addActionListener(this);
        add(submitButton);


        backButton = new JButton("Back");
        backButton.setBounds(300, 410, 120, 30);
        backButton.addActionListener(this);
        add(backButton);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == submitButton) {
            String idType = idTypeChoice.getSelectedItem();
            String number = numberField.getText();
            String patientName = patientNameField.getText();
            String doctorName = doctorNameField.getText();
            String department = departmentField.getText();
            String time = timeField.getText();
            String date = dateField.getText();
            String phone = phoneField.getText();

            try {
                Conn c = new Conn();
                String query = "INSERT INTO appointment (id_type, number, patient_name, doctor_name, department, time, date, phone) VALUES ('"
                        + idType + "', '" + number + "', '" + patientName + "', '" + doctorName + "', '"
                        + department + "', '" + time + "', '" + date + "', '" + phone + "')";
                c.statement.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Patient successfully enrolled!");
                setVisible(false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (ae.getSource() == backButton) {
            setVisible(false);
        }
    }

    public static void main(String[] args) {
        new Appointment();
    }
}
