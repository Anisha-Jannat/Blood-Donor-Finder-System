
package bdf;

import javax.swing.*;

import java.awt.*;

public class RegistrationPanel extends JFrame {

    DonorManager manager;
    DonorTablePanel table;

    public RegistrationPanel(DonorManager manager, DonorTablePanel table) {

        this.manager = manager;
        this.table = table;

        setTitle("Blood Donor Finder System");
        setSize(540, 280);
        setLayout(null);
        setResizable(false);

        JLabel title = new JLabel("Register a Donor", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 22));
        title.setBounds(100, 5, 340, 35);
        add(title);

        JSeparator line = new JSeparator();
        line.setBounds(15, 45, 495, 2);
        add(line);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(45, 65, 80, 25);
        add(nameLabel);

        JTextField name = new JTextField();
        name.setBounds(130, 65, 210, 25);
        add(name);

        JLabel phoneLabel = new JLabel("Phone:");
        phoneLabel.setBounds(45, 100, 80, 25);
        add(phoneLabel);

        JTextField phone = new JTextField();
        phone.setBounds(130, 100, 210, 25);
        add(phone);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(45, 135, 80, 25);
        add(addressLabel);

        JTextField address = new JTextField();
        address.setBounds(130, 135, 210, 25);
        add(address);

        JLabel bloodLabel = new JLabel("Blood Group:");
        bloodLabel.setBounds(45, 170, 85, 25);
        add(bloodLabel);

        String group[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

        JComboBox cb = new JComboBox(group);
        cb.setBounds(130, 170, 210, 25);
        add(cb);

        JButton register = new JButton("Register");
        register.setBounds(130, 210, 100, 28);
        add(register);

        JButton clear = new JButton("Clear");
        clear.setBounds(240, 210, 100, 28);
        add(clear);

        JLabel drop = new JLabel("💧", SwingConstants.CENTER);
        drop.setForeground(Color.RED);
        drop.setFont(new Font("Serif", Font.BOLD, 65));
        drop.setBounds(380, 65, 120, 90);
        add(drop);

        JLabel slogan = new JLabel(
            "<html><center>Donate Blood<br>Save Lives</center></html>",
            SwingConstants.CENTER
        );
        slogan.setFont(new Font("Serif", Font.BOLD, 17));
        slogan.setBounds(370, 150, 140, 45);
        add(slogan);

        register.addActionListener(e -> {

            String n = name.getText().trim();
            String p = phone.getText().trim();
            String a = address.getText().trim();
            String blood = cb.getSelectedItem().toString();

            if (n.equals("") || p.equals("") || a.equals("")) {
                JOptionPane.showMessageDialog(this, "Please fill all fields");
            }
            else if (!p.matches("01[3-9][0-9]{8}")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid phone number");
            }
            else {
                Donor d = new Donor(n, p, a, blood);

                manager.addDonor(d);
                table.loadDonors();

                JOptionPane.showMessageDialog(this, "Donor Registered Successfully");

                name.setText("");
                phone.setText("");
                address.setText("");
            }
        });

        clear.addActionListener(e -> {
            name.setText("");
            phone.setText("");
            address.setText("");
        });

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocation(450, 30);
        setVisible(true);
    }
}
