import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class PoliceStationGUI extends JFrame {
    private CriminalManager manager;
    private JTextField serialField, nameField, crimeField, locationField;
    private JComboBox<String> punishmentBox;
    private JLabel statusLabel;
    private JTable table;
    private DefaultTableModel tableModel;

    public PoliceStationGUI() {
        super("Police Station Criminal Tracker");

        manager = new CriminalManager();
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLUE);
        topPanel.setPreferredSize(new Dimension(900, 50));
        JLabel title = new JLabel("CRIMINAL WANTED LIST");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        topPanel.add(title);
        add(topPanel, BorderLayout.NORTH);

       
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setBorder(BorderFactory.createTitledBorder("Add Criminal"));
        formPanel.setPreferredSize(new Dimension(300, 600));

        JPanel serialPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        serialPanel.add(new JLabel("Serial No:"));
        serialField = new JTextField(15);
        serialPanel.add(serialField);

        JPanel namePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        namePanel.add(new JLabel("Criminal Name:"));
        nameField = new JTextField(15);
        namePanel.add(nameField);

        JPanel crimePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        crimePanel.add(new JLabel("Crime:"));
        crimeField = new JTextField(15);
        crimePanel.add(crimeField);

        JPanel punishmentPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        punishmentPanel.add(new JLabel("Punishment:"));
        punishmentBox = new JComboBox<>(new String[]{
            "Jail Time", "Fines", "Probation", "Community Service", "Restitution", "House Arrest",
            "Counseling", "Death Penalty", "Life Sentence", "Death by Injection", "Parole", "Confiscation of Property",
            "Rehabilitation", "Public Service", "Suspended Sentence", "Monitoring", "Drug Testing", "Counseling Programs",
            "Preventive Detention", "Seizure of Assets", "Compensation to Victim", "Banning from Public Office",
            "Discharge from Military", "Exile", "Work Release", "Community Restitution", "Home Confinement", "Paying for Damages",
            "Prison Time", "Cease Orders", "Juvenile Detention"
        });
        punishmentPanel.add(punishmentBox);

        JPanel locationPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        locationPanel.add(new JLabel("Known Location:"));
        locationField = new JTextField(15);
        locationPanel.add(locationField);

        
        formPanel.add(serialPanel);
        formPanel.add(namePanel);
        formPanel.add(crimePanel);
        formPanel.add(punishmentPanel);
        formPanel.add(locationPanel);

        
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        JButton addButton = new JButton("Add Criminal");
        JButton updateButton = new JButton("Update Criminal");
        JButton deleteButton = new JButton("Delete Criminal");
        
        buttonPanel.add(addButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(deleteButton);
        
        formPanel.add(buttonPanel);

        
        statusLabel = new JLabel(" ");
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        formPanel.add(statusLabel);

        add(formPanel, BorderLayout.WEST);

       
        tableModel = new DefaultTableModel(new Object[]{"Serial", "Name", "Crime", "Punishment", "Location"}, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int serial = Integer.parseInt(serialField.getText());
                    String name = nameField.getText();
                    String crime = crimeField.getText();
                    String punishment = (String) punishmentBox.getSelectedItem();
                    String location = locationField.getText();

                    
                    if (manager.getCriminalBySerial(serial) != null) {
                        JOptionPane.showMessageDialog(PoliceStationGUI.this, 
                            "Error: Criminal with this serial number already exists.");
                        return;
                    }

                    Criminal c = new Criminal(serial, name, crime, punishment, location);
                    manager.addCriminal(c);

                    tableModel.addRow(new Object[]{serial, name, crime, punishment, location});
                    statusLabel.setText("Investigation in Process - Check out the Criminals Crime Table List");

                    serialField.setText("");
                    nameField.setText("");
                    crimeField.setText("");
                    locationField.setText("");
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(PoliceStationGUI.this, 
                        "Error: Please enter a valid serial number.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(PoliceStationGUI.this, 
                        "Error: Please fill all fields correctly.");
                }
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int serial = Integer.parseInt(serialField.getText());
                    Criminal c = manager.getCriminalBySerial(serial);
                    if (c != null) {
                        c.setName(nameField.getText());
                        c.setCrime(crimeField.getText());
                        c.setPunishment((String) punishmentBox.getSelectedItem());
                        c.setLocation(locationField.getText());

                        
                        for (int i = 0; i < tableModel.getRowCount(); i++) {
                            if ((Integer) tableModel.getValueAt(i, 0) == serial) {
                                tableModel.setValueAt(c.getName(), i, 1);
                                tableModel.setValueAt(c.getCrime(), i, 2);
                                tableModel.setValueAt(c.getPunishment(), i, 3);
                                tableModel.setValueAt(c.getLocation(), i, 4);
                                break;
                            }
                        }
                        statusLabel.setText("Criminal Updated");
                    } else {
                        statusLabel.setText("Criminal not found!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(PoliceStationGUI.this, 
                        "Error: Please enter a valid serial number.");
                }
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int serial = Integer.parseInt(serialField.getText());
                    if (manager.deleteCriminal(serial)) {
                        
                        for (int i = 0; i < tableModel.getRowCount(); i++) {
                            if ((Integer) tableModel.getValueAt(i, 0) == serial) {
                                tableModel.removeRow(i);
                                break;
                            }
                        }
                        statusLabel.setText("Criminal Deleted");
                    } else {
                        statusLabel.setText("Criminal not found!");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(PoliceStationGUI.this, 
                        "Error: Please enter a valid serial number.");
                }
            }
        });

        setVisible(true);
    }
}