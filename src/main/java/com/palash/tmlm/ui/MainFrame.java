package com.palash.tmlm.ui;

import com.palash.tmlm.dao.TransformerDao;
import com.palash.tmlm.model.Transformer;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class MainFrame extends JFrame {
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"ID", "Asset Code", "Location", "Capacity (kVA)", "Manufacturer", "Status"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };

    public MainFrame() {
        setTitle("Transformer Maintenance Management - Demonstration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(950, 560);
        setLocationRelativeTo(null);

        JLabel heading = new JLabel("Transformer Equipment Register");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 22f));
        heading.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));

        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        JButton refresh = new JButton("Refresh");
        JButton add = new JButton("Register Transformer");
        refresh.addActionListener(e -> loadRows());
        add.addActionListener(e -> addTransformer());

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actions.add(add);
        actions.add(refresh);

        add(heading, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
        loadRows();
    }

    private void loadRows() {
        model.setRowCount(0);
        try {
            List<Transformer> rows = new TransformerDao().findAll();
            for (Transformer t : rows) {
                model.addRow(new Object[]{t.id(), t.assetCode(), t.location(),
                        t.capacityKva(), t.manufacturer(), t.status()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Could not load records. Check MySQL setup and connection settings.\n" + ex.getMessage(),
                    "Database connection", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addTransformer() {
        JTextField code = new JTextField();
        JTextField location = new JTextField();
        JTextField capacity = new JTextField();
        JTextField manufacturer = new JTextField();
        JTextField date = new JTextField(LocalDate.now().toString());
        JComboBox<String> status = new JComboBox<>(new String[]{"ACTIVE", "UNDER_MAINTENANCE", "RETIRED"});

        Object[] fields = {"Asset code:", code, "Location:", location, "Capacity (kVA):", capacity,
                "Manufacturer:", manufacturer, "Installation date (YYYY-MM-DD):", date, "Status:", status};
        int result = JOptionPane.showConfirmDialog(this, fields, "Register transformer",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result != JOptionPane.OK_OPTION) return;

        try {
            if (code.getText().isBlank() || location.getText().isBlank())
                throw new IllegalArgumentException("Asset code and location are required.");
            double kva = Double.parseDouble(capacity.getText().trim());
            if (kva <= 0) throw new IllegalArgumentException("Capacity must be greater than zero.");
            Date installation = Date.valueOf(LocalDate.parse(date.getText().trim()));
            new TransformerDao().add(code.getText().trim(), location.getText().trim(), kva,
                    manufacturer.getText().trim(), installation, (String) status.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Transformer registered successfully.");
            loadRows();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Could not save transformer: " + ex.getMessage(),
                    "Validation / database error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
