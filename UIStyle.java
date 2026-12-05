
package bdf;

import javax.swing.*;

import javax.swing.border.*;
import java.awt.*;

public class UIStyle {

    public static void styleTitle(JLabel label) {
        label.setFont(new Font("Serif", Font.BOLD, 28));
        label.setForeground(Color.BLACK);
    }

    public static void styleLabel(JLabel label) {
        label.setFont(new Font("Serif", Font.BOLD, 16));
        label.setForeground(Color.BLACK);
    }

    public static void styleField(JTextField field) {
        field.setFont(new Font("Serif", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        field.setBackground(Color.WHITE);
        field.setForeground(Color.BLACK);
    }

    public static void styleButton(JButton button) {
        button.setFont(new Font("Serif", Font.BOLD, 16));
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        button.setFocusPainted(false);
    }

    public static void styleComboBox(JComboBox cb) {
        cb.setFont(new Font("Serif", Font.PLAIN, 16));
        cb.setBackground(Color.WHITE);
        cb.setForeground(Color.BLACK);
    }

    public static void styleTable(JTable table) {
        table.setFont(new Font("Serif", Font.PLAIN, 15));
        table.setRowHeight(35);
        table.setForeground(Color.BLACK);
        table.setBackground(Color.WHITE);
        table.setGridColor(Color.BLACK);

        table.getTableHeader().setFont(
            new Font("Serif", Font.BOLD, 16)
        );

        table.getTableHeader().setBackground(Color.WHITE);
        table.getTableHeader().setForeground(Color.BLACK);
    }
}
