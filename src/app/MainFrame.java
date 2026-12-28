
package app;

// Java library imports
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.BorderFactory;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Font;


// Project imports
import model.Vehicle;
import service.VehicleService;

public class MainFrame extends JFrame {

    private JTextField regField;
    private JTextField typeField;
    private JTextField driverField;
    private JTextField destinationField;

    private JTable vehicleTable;
    private DefaultTableModel tableModel;

    private final VehicleService service = new VehicleService();

    public MainFrame() {

        setTitle("Vehicle Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createGUI();
    }

    private void createGUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        mainPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        );

        JLabel heading = new JLabel(
            "VEHICLE MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 24));

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));

        regField = new JTextField();
        typeField = new JTextField();
        driverField = new JTextField();
        destinationField = new JTextField();

        formPanel.add(new JLabel("Registration Number:"));
        formPanel.add(regField);

        formPanel.add(new JLabel("Vehicle Type:"));
        formPanel.add(typeField);

        formPanel.add(new JLabel("Driver Name:"));
        formPanel.add(driverField);

        formPanel.add(new JLabel("Destination:"));
        formPanel.add(destinationField);

        JButton registerButton = new JButton("Register Vehicle");
        JButton dispatchButton = new JButton("Dispatch Vehicle");

        formPanel.add(registerButton);
        formPanel.add(dispatchButton);

        String[] columns = {
            "Registration",
            "Vehicle Type",
            "Driver",
            "Destination",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0);

        vehicleTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(vehicleTable);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        registerButton.addActionListener(
            e -> registerVehicle()
        );

        dispatchButton.addActionListener(
            e -> dispatchVehicle()
        );

        add(mainPanel);
    }

    private void registerVehicle() {

        String reg = regField.getText().trim();
        String type = typeField.getText().trim();
        String driver = driverField.getText().trim();
        String destination = destinationField.getText().trim();

        if (reg.isEmpty() || type.isEmpty()
                || driver.isEmpty() || destination.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );

            return;
        }

        Vehicle vehicle = new Vehicle(
            reg, type, driver, destination
        );

        boolean result = service.registerVehicle(vehicle);

        if (result) {

            JOptionPane.showMessageDialog(
                this, "Vehicle Registered Successfully!"
            );

            refreshTable();
            clearFields();

        } else {

            JOptionPane.showMessageDialog(
                this, "Vehicle Already Exists!"
            );
        }
    }

    private void dispatchVehicle() {

        int selectedRow = vehicleTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a vehicle!"
            );

            return;
        }

        String registration = tableModel.getValueAt(
            selectedRow, 0
        ).toString();

        boolean result = service.dispatchVehicle(registration);

        if (result) {

            JOptionPane.showMessageDialog(
                this, "Vehicle Dispatched Successfully!"
            );

            refreshTable();

        } else {

            JOptionPane.showMessageDialog(
                this, "Vehicle is already dispatched!"
            );
        }
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Vehicle v : service.getVehicles()) {

            tableModel.addRow(new Object[] {
                v.getRegistrationNumber(),
                v.getVehicleType(),
                v.getDriverName(),
                v.getDestination(),
                v.getStatus()
            });
        }
    }

    private void clearFields() {

        regField.setText("");
        typeField.setText("");
        driverField.setText("");
        destinationField.setText("");
    }
}
