package pawpal;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.io.IOException;

public class PawPalForm {

    private JPanel mainPanel;
    private JTextField nameField;
    private JTextField ageField;
    private JTextField breedField;
    private JComboBox<String> statusComboBox;
    private JComboBox<String> sizeComboBox;
    private JButton addButton;
    private JTable dogsTable;
    private JButton updateButton;
    private JButton deleteButton;
    private JButton adoptButton;
    private JButton exportButton;

    private DogManager manager;
    private Dog selectedDog;
    private ArrayList<Dog> dogs;

    public PawPalForm() {
        manager = new DogManager();

        statusComboBox.addItem("U skloništu");
        statusComboBox.addItem("Udomljen");
        statusComboBox.addItem("Na liječenju");

        sizeComboBox.addItem("Mali");
        sizeComboBox.addItem("Srednji");
        sizeComboBox.addItem("Veliki");

        loadDataIntoTable();

        dogsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        dogsTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = dogsTable.getSelectedRow();

                if (row >= 0) {
                    selectedDog = dogs.get(row);

                    nameField.setText(selectedDog.getName());
                    ageField.setText(String.valueOf(selectedDog.getAge()));
                    breedField.setText(selectedDog.getBreed());

                    statusComboBox.setSelectedItem(selectedDog.getStatus());
                    sizeComboBox.setSelectedItem(selectedDog.getSize());
                } else {
                    selectedDog = null;
                }
            }
        });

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

        updateButton.addActionListener(e -> {

            if (selectedDog == null) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa iz tabele!");
                return;
            }

            try {
                String name = nameField.getText().trim();
                int age = Integer.parseInt(ageField.getText().trim());
                String breed = breedField.getText().trim();

                String status = (String) statusComboBox.getSelectedItem();
                String size = (String) sizeComboBox.getSelectedItem();

                if (name.isEmpty() || breed.isEmpty() || age < 0) {
                    JOptionPane.showMessageDialog(null,
                            "Podaci nisu ispravni!");
                    return;
                }

                Dog dog = new Dog(name, age, breed, status, size);

                manager.updateDog(selectedDog.getId(), dog);

                loadDataIntoTable();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Podaci su uspjesno azurirani!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null,
                        "Dob mora biti cijeli broj!");
            }
        });

        deleteButton.addActionListener(e -> {

            if (selectedDog == null) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa iz tabele!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Jeste li sigurni da zelite izbrisati ovaj karton?",
                    "Potvrda brisanja",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                manager.deleteDog(selectedDog.getId());

                loadDataIntoTable();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas je uspjesno izbrisan!");
            }
        });

        adoptButton.addActionListener(e -> {

            if (selectedDog == null) {
                JOptionPane.showMessageDialog(null,
                        "Prvo odaberite psa iz tabele!");
                return;
            }

            if (selectedDog.getStatus().equals("Udomljen")) {
                JOptionPane.showMessageDialog(null,
                        "Ovaj pas je vec udomljen!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(
                    null,
                    "Jeste li sigurni da zelite udomiti ovog psa?",
                    "Potvrda udomljavanja",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {

                manager.adoptDog(selectedDog.getId());

                loadDataIntoTable();

                nameField.setText("");
                ageField.setText("");
                breedField.setText("");

                JOptionPane.showMessageDialog(null,
                        "Pas je uspjesno udomljen!");
            }
        });

        exportButton.addActionListener(e -> {

            try {
                manager.exportReport();

                JOptionPane.showMessageDialog(null,
                        "Izvjestaj je uspjesno sacuvan!");

            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null,
                        "Greska pri kreiranju izvjestaja!");
            }
        });

    }

    private void loadDataIntoTable() {

        dogs = manager.getAllDogs();
        selectedDog = null;

        DefaultTableModel model = new DefaultTableModel();

        model.addColumn("Ime");
        model.addColumn("Dob");
        model.addColumn("Pasmina");
        model.addColumn("Status");
        model.addColumn("Veličina");

        for (Dog dog : dogs) {
            model.addRow(new Object[]{
                    dog.getName(),
                    dog.getAge(),
                    dog.getBreed(),
                    dog.getStatus(),
                    dog.getSize()
            });
        }

        dogsTable.setModel(model);
        dogsTable.setRowHeight(25);
        dogsTable.getTableHeader().setReorderingAllowed(false);
        dogsTable.setDefaultEditor(Object.class, null);
        dogsTable.clearSelection();
    }

    public JPanel getMainPanel() {
        return mainPanel;
    }
}
