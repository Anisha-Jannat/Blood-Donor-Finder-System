package bdf;

import javax.swing.*;

public class SearchPanel extends JFrame {

    DonorManager manager;

    public SearchPanel(DonorManager manager) {

        this.manager = manager;

        setTitle("Donor Search");
        setSize(300, 200);
        setLayout(null);

        JLabel l = new JLabel("Blood Group:");
        l.setBounds(30, 30, 100, 25);
        add(l);

        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

        JComboBox cb = new JComboBox(groups);
        cb.setBounds(130, 30, 100, 25);
        add(cb);

        JButton b = new JButton("Search");
        b.setBounds(80, 80, 100, 30);
        add(b);

        b.addActionListener(e -> {

            String blood = cb.getSelectedItem().toString();

            String result = manager.searchDonor(blood);

            JOptionPane.showMessageDialog(this, result);
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(450, 100);
        setVisible(true);
    }
}
