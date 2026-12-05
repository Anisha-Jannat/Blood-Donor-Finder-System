
package bdf;

import javax.swing.*;

public class SearchPanel extends JFrame {

    DonorManager manager;

    public SearchPanel(DonorManager manager) {

        this.manager = manager;

        setTitle("Blood Donor Finder System");
        setSize(390, 280);
        setLayout(null);
        setResizable(false);

        JLabel title = new JLabel("Search Donor", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Serif", java.awt.Font.BOLD, 20));
        title.setBounds(80, 5, 220, 30);
        add(title);

        JSeparator line = new JSeparator();
        line.setBounds(15, 38, 350, 2);
        add(line);

        JLabel l = new JLabel("Blood Group:");
        l.setBounds(20, 55, 90, 25);
        add(l);

        String groups[] = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};

        JComboBox cb = new JComboBox(groups);
        cb.setBounds(110, 55, 150, 25);
        add(cb);

        JTextArea result = new JTextArea();
        result.setEditable(false);
        result.setFont(new java.awt.Font("Serif", java.awt.Font.PLAIN, 15));

        JScrollPane sp = new JScrollPane(result);
        sp.setBounds(15, 130, 350, 100);
        add(sp);

        JButton b = new JButton("Search");
        b.setBounds(125, 90, 130, 30);
        add(b);

        b.addActionListener(e -> {

            String blood = cb.getSelectedItem().toString();

            String data = manager.searchDonor(blood);

            result.setText(data);
        });

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(500, 330);
        setVisible(true);
    }
}
