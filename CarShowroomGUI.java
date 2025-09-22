import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;


public class CarShowroomGUI extends JFrame {
    private Showroom showroom = new Showroom();
    private DefaultTableModel carTableModel, empTableModel;

    public CarShowroomGUI() {
        setTitle("Car Showroom Management");
        setBackground(Color.BLACK);
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();
        tabs.add("Cars", createCarPanel());
        tabs.add("Employees", createEmployeePanel());

        add(tabs, BorderLayout.CENTER);
    }

    private JPanel createCarPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Input fields
        JTextField idField = new JTextField(12);
        JTextField modelField = new JTextField(10);
        JTextField priceField = new JTextField(7);
        JButton addBtn = new JButton("Add Car");

        JPanel input = new JPanel();
        input.add(new JLabel("Brand:")); input.add(idField);
        input.add(new JLabel("Model:")); input.add(modelField);
        input.add(new JLabel("Price:")); input.add(priceField);
        input.add(addBtn);

        // Table
        carTableModel = new DefaultTableModel(new String[]{"Brand","Model","Price"}, 0);
        JTable table = new JTable(carTableModel);

        addBtn.addActionListener(e -> {
            String id = idField.getText();
            String model = modelField.getText();
            double price = Double.parseDouble(priceField.getText());
            Car car = new Car(id, model, price);
            showroom.addCar(car);
            carTableModel.addRow(new Object[]{id, model, price, "-"});
            idField.setText(""); modelField.setText(""); priceField.setText("");
        });


        panel.add(input, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private JPanel createEmployeePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JTextField idField = new JTextField(5);
        JTextField nameField = new JTextField(10);
        JTextField posField = new JTextField(10);
        JButton addBtn = new JButton("Add Employee");

        JPanel input = new JPanel();
        input.add(new JLabel("ID:")); input.add(idField);
        input.add(new JLabel("Name:")); input.add(nameField);
        input.add(new JLabel("Position:")); input.add(posField);
        input.add(addBtn);

        empTableModel = new DefaultTableModel(new String[]{"ID","Name","Position"}, 0);
        JTable table = new JTable(empTableModel);

        addBtn.addActionListener(e -> {
            Employee emp = new Employee(idField.getText(), nameField.getText(), posField.getText());
            showroom.addEmployee(emp);
            empTableModel.addRow(new Object[]{emp.getId(), emp.getName(), emp.getPosition()});
            idField.setText(""); nameField.setText(""); posField.setText("");
        });

        panel.add(input, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

}