
package bdf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DonorTablePanel extends JFrame {

    DonorManager manager;
    DefaultTableModel model;

    public DonorTablePanel(DonorManager manager) {

        this.manager = manager;

        setTitle("Blood Donor Finder System");
        setSize(390, 280);
        setLayout(null);
        setResizable(false);

        JLabel title = new JLabel("Donor List", SwingConstants.CENTER);
        title.setFont(new java.awt.Font("Serif", java.awt.Font.BOLD, 20));
        title.setBounds(80, 5, 220, 30);
        add(title);

        JSeparator line = new JSeparator();
        line.setBounds(15, 38, 350, 2);
        add(line);

        model = new DefaultTableModel();

        model.addColumn("Name");
        model.addColumn("Phone");
        model.addColumn("Address");
        model.addColumn("Blood Group");

        JTable table = new JTable(model);
        table.setRowHeight(23);

        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(15, 50, 350, 145);
        add(sp);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(125, 205, 120, 30);
        add(refresh);

        refresh.addActionListener(e -> {
            loadDonors();
        });

        loadDonors();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(100, 330);
        setVisible(true);
    }

    public void loadDonors() {

        model.setRowCount(0);

        for (int i = 0; i < manager.count; i++) {

            model.addRow(new Object[] {
                manager.donors[i].getName(),
                manager.donors[i].getPhone(),
                manager.donors[i].getAddress(),
                manager.donors[i].getBloodGroup()
            });
        }
    }
}
