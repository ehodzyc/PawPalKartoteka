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
