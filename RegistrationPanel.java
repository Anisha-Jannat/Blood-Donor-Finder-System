
package bdf;

import javax.swing.*;

public class RegistrationPanel {

    DonorManager manager;
    DonorTablePanel table;

    public RegistrationPanel(DonorManager manager, DonorTablePanel table) {

        this.manager = manager;
        this.table = table;

        JFrame f = new JFrame("Registration");

        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField address = new JTextField();

        String group[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        JComboBox cb = new JComboBox(group);

        f.setLayout(null);

        f.add(new JLabel("Name:")).setBounds(30, 20, 80, 25);
        name.setBounds(120, 20, 130, 25);
        f.add(name);

        f.add(new JLabel("Phone:")).setBounds(30, 60, 80, 25);
        phone.setBounds(120, 60, 130, 25);
        f.add(phone);

        f.add(new JLabel("Address:")).setBounds(30, 100, 80, 25);
        address.setBounds(120, 100, 130, 25);
        f.add(address);

        f.add(new JLabel("Blood Group:")).setBounds(30, 140, 90, 25);
        cb.setBounds(120, 140, 130, 25);
        f.add(cb);

        JButton b = new JButton("Register");
        b.setBounds(90, 185, 110, 30);
        f.add(b);

        b.addActionListener(e -> {

            String n = name.getText().trim();
            String p = phone.getText().trim();
            String a = address.getText().trim();
            String blood = cb.getSelectedItem().toString();

            if (n.equals("") || p.equals("") || a.equals("")) {
                JOptionPane.showMessageDialog(f, "Please fill all fields");
            }

            else if (!p.matches("01[3-9][0-9]{8}")) {
                JOptionPane.showMessageDialog(f, "Please enter a valid phone number");
            }

            else {

                Donor d = new Donor(n, p, a, blood);

                manager.addDonor(d);

                table.loadDonors();

                JOptionPane.showMessageDialog(f, "Donor Registered Successfully");

                name.setText("");
                phone.setText("");
                address.setText("");

            }

        });

        f.setSize(320, 290);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocation(100, 100);
        f.setVisible(true);

    }

}
