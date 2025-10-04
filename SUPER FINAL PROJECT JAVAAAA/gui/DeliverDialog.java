package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class DeliverDialog extends JDialog {
    private String[] selection;

    public DeliverDialog(JFrame parent, DefaultTableModel storageModel, DefaultTableModel courierModel) {
        super(parent, "Assign Courier", true);
        setSize(500, 400);
        setLayout(new BorderLayout());

        // STORAGE TABLE
        JTable storageTable = new JTable(storageModel);
        JScrollPane scroll1 = new JScrollPane(storageTable);

        // COURIER TABLE
        JTable courierTable = new JTable(courierModel);
        JScrollPane scroll2 = new JScrollPane(courierTable);

        // SPLIT VIEW
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scroll1, scroll2);
        splitPane.setDividerLocation(150);
        add(splitPane, BorderLayout.CENTER);

        // BUTTONS
        JPanel btnPanel = new JPanel();
        JButton assignBtn = new JButton("Assign");
        JButton cancelBtn = new JButton("Cancel");
        btnPanel.add(assignBtn);
        btnPanel.add(cancelBtn);
        add(btnPanel, BorderLayout.SOUTH);

        // ACTIONS
        assignBtn.addActionListener(e -> {
            int itemRow = storageTable.getSelectedRow();
            int courierRow = courierTable.getSelectedRow();

            if (itemRow >= 0 && courierRow >= 0) {
                String itemCode = storageModel.getValueAt(itemRow, 0).toString();
                String driverCode = courierModel.getValueAt(courierRow, 0).toString();
                String plate = courierModel.getValueAt(courierRow, 2).toString();

                selection = new String[]{itemCode, driverCode, plate};
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Select both an item and a courier.");
            }
        });

        cancelBtn.addActionListener(e -> {
            selection = null;
            dispose();
        });

        setLocationRelativeTo(parent);
        setVisible(true);
    }

    public String[] getSelection() {
        return selection;
    }
}
