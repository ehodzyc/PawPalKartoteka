package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class PawPalForm {

    private JPanel mainPanel;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField breedField;
    private JComboBox<String> statusComboBox;
    private JComboBox<String> sizeComboBox;
    private JButton addButton;
    private JTable dogsTable;

    private DogManager manager;

    public PawPalForm() {
        manager = new DogManager();

        statusComboBox.addItem("U skloništu");
        statusComboBox.addItem("Udomljen");
        statusComboBox.addItem("Na liječenju");

        sizeComboBox.addItem("Mali");
        sizeComboBox.addItem("Srednji");
        sizeComboBox.addItem("Veliki");

        loadDataIntoTable();

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String breed = breedField.getText().trim();

                String status = (String) statusComboBox.getSelectedItem();
                String size = (String) sizeComboBox.getSelectedItem();

                if (name.isEmpty() || breed.isEmpty()) {
                    JOptionPane.showMessageDialog(null,
                            "Ime i pasmina ne mogu biti prazni!");
                    return;
                }

                if (age < 0) {
                    JOptionPane.showMessageDialog(null,
                            "Dob ne moze biti negativna!");
                    return;
                }

                Dog dog = new Dog(name, age, breed, status, size);

                manager.addDog(dog);

                loadDataIntoTable();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas je uspjesno upisan!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti cijeli broj!");
            }
        });

    }

    private void loadDataIntoTable() {

        ArrayList<Dog> list = manager.getAllDogs();

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Veličina");

        for (Dog dog : list) {
            model.addRow(new Object[]{
                    dog.getName(),
                    dog.getAge(),
                    dog.getBreed(),
                    dog.getStatus(),
                    dog.getSize()
            });
        }

        dogsTable.setModel(model);
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}
