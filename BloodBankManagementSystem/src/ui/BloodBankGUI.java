
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import service.BloodBankService;
import model.Donor;

public class BloodBankGUI extends JFrame {

    private JTextField idField, nameField, ageField;
    private JTextField phoneField, cityField;

    private JComboBox<String> bloodGroupBox;

    private JTable table;
    private DefaultTableModel tableModel;

    private BloodBankService service = new BloodBankService();

    public BloodBankGUI() {

        setTitle("Blood Bank Management System");
        setSize(850, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        phoneField = new JTextField();
        cityField = new JTextField();

        bloodGroupBox = new JComboBox<>(
            new String[]{"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}
        );

        formPanel.add(new JLabel("Donor ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Blood Group:"));
        formPanel.add(bloodGroupBox);

        formPanel.add(new JLabel("City:"));
        formPanel.add(cityField);

        String[] columns = {
            "Donor ID", "Name", "Age",
            "Phone", "Blood Group", "City"
        };

        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        JButton addButton = new JButton("Add");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton searchButton = new JButton("Search");
        JButton clearButton = new JButton("Clear");

        JPanel buttonPanel = new JPanel();

        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(searchButton);
        buttonPanel.add(clearButton);

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addDonor());
        updateButton.addActionListener(e -> updateDonor());
        deleteButton.addActionListener(e -> deleteDonor());
        searchButton.addActionListener(e -> searchDonor());
        clearButton.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedDonor();
            }
        });

        setVisible(true);
    }

    private void addDonor() {

        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();
            String phone = phoneField.getText().trim();
            String blood = (String) bloodGroupBox.getSelectedItem();
            String city = cityField.getText().trim();

            if (id.isEmpty() || name.isEmpty() ||
                ageText.isEmpty() || phone.isEmpty() ||
                city.isEmpty()) {

                JOptionPane.showMessageDialog(this,
                    "Please fill all fields!");
                return;
            }

            if (service.searchDonor(id) != null) {
                JOptionPane.showMessageDialog(this,
                    "Donor ID already exists!");
                return;
            }

            int age = Integer.parseInt(ageText);

            if (age <= 0) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid age!");
                return;
            }

            Donor donor = new Donor(
                id, name, age, phone, blood, city
            );

            service.addDonor(donor);

            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(this,
                "Donor Added Successfully!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Age must be a number!");
        }
    }

    private void updateDonor() {

        try {
            String id = idField.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Enter Donor ID!");
                return;
            }

            int age = Integer.parseInt(ageField.getText().trim());

            boolean updated = service.updateDonor(
                id,
                nameField.getText().trim(),
                age,
                phoneField.getText().trim(),
                (String) bloodGroupBox.getSelectedItem(),
                cityField.getText().trim()
            );

            if (updated) {
                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                    "Donor Updated Successfully!");
            } else {
                JOptionPane.showMessageDialog(this,
                    "Donor Not Found!");
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                "Enter a valid age!");
        }
    }

    private void deleteDonor() {

        String id = idField.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "Enter Donor ID!");
            return;
        }

        boolean deleted = service.deleteDonor(id);

        if (deleted) {
            refreshTable();
            clearFields();

            JOptionPane.showMessageDialog(this,
                "Donor Deleted Successfully!");
        } else {
            JOptionPane.showMessageDialog(this,
                "Donor Not Found!");
        }
    }

    private void searchDonor() {

        String id = idField.getText().trim();

        Donor donor = service.searchDonor(id);

        if (donor != null) {
            nameField.setText(donor.getName());
            ageField.setText(String.valueOf(donor.getAge()));
            phoneField.setText(donor.getPhone());
            bloodGroupBox.setSelectedItem(donor.getBloodGroup());
            cityField.setText(donor.getCity());

            JOptionPane.showMessageDialog(this,
                "Donor Found!");
        } else {
            JOptionPane.showMessageDialog(this,
                "Donor Not Found!");
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Donor donor : service.getAllDonors()) {

            Object[] row = {
                donor.getDonorId(),
                donor.getName(),
                donor.getAge(),
                donor.getPhone(),
                donor.getBloodGroup(),
                donor.getCity()
            };

            tableModel.addRow(row);
        }
    }

    private void loadSelectedDonor() {

        int row = table.getSelectedRow();

        if (row >= 0) {
            idField.setText(tableModel.getValueAt(row, 0).toString());
            nameField.setText(tableModel.getValueAt(row, 1).toString());
            ageField.setText(tableModel.getValueAt(row, 2).toString());
            phoneField.setText(tableModel.getValueAt(row, 3).toString());

            bloodGroupBox.setSelectedItem(
                tableModel.getValueAt(row, 4).toString()
            );

            cityField.setText(tableModel.getValueAt(row, 5).toString());
        }
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        cityField.setText("");

        bloodGroupBox.setSelectedIndex(0);
        table.clearSelection();
    }
}
