
package bdf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;

public class DonorTablePanel extends JFrame {

    DonorManager manager;
    DefaultTableModel model;

    public DonorTablePanel(DonorManager manager) {

        this.manager = manager;

        setTitle("Donor List");
        setSize(550, 300);
        setLayout(new BorderLayout());

        model = new DefaultTableModel();

        model.addColumn("Name");
        model.addColumn("Phone");
        model.addColumn("Address");
        model.addColumn("Blood Group");

        JTable table = new JTable(model);

        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh");
        add(refresh, BorderLayout.SOUTH);

        refresh.addActionListener(e -> {
            loadDonors();
        });

        loadDonors();

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocation(800, 100);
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
