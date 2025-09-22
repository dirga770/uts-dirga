import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ZooFrame extends JFrame {
    private JTextField nameField, ageField, furColorField;
    private JCheckBox canFlyCheckbox;
    private JComboBox<String> animalTypeBox;
    private JTextArea displayArea;
    private ArrayList<Animal> animalList;

    public ZooFrame() {
        setTitle("Digital Zoo Manager");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        animalList = new ArrayList<>();

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(6, 2));

        inputPanel.add(new JLabel("Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Age:"));
        ageField = new JTextField();
        inputPanel.add(ageField);

        inputPanel.add(new JLabel("Animal Type:"));
        animalTypeBox = new JComboBox<>(new String[] { "Generic Mammal", "Generic Bird" });
        inputPanel.add(animalTypeBox);

        inputPanel.add(new JLabel("Fur Color:"));
        furColorField = new JTextField();
        inputPanel.add(furColorField);

        inputPanel.add(new JLabel("Can Fly?"));
        canFlyCheckbox = new JCheckBox();
        inputPanel.add(canFlyCheckbox);

        JButton addButton = new JButton("Add Animal");
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        // Display Area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Action Listener
        addButton.addActionListener(e -> addAnimal());

        // Update field visibility on combo box selection
        animalTypeBox.addActionListener(e -> updateFields());

        updateFields();
        setVisible(true);
    }

    private void updateFields() {
        String selectedType = (String) animalTypeBox.getSelectedItem();
        boolean isMammal = selectedType.equals("Generic Mammal");
        furColorField.setEnabled(isMammal);
        canFlyCheckbox.setEnabled(!isMammal);
    }

    private void addAnimal() {
        String name = nameField.getText();
        int age;

        try {
            age = Integer.parseInt(ageField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid age.");
            return;
        }

        String selectedType = (String) animalTypeBox.getSelectedItem();
        Animal animal = null;

        if (selectedType.equals("Generic Mammal")) {
            String furColor = furColorField.getText();
            animal = new Mammal(name, age, furColor);
        } else if (selectedType.equals("Generic Bird")) {
            boolean canFly = canFlyCheckbox.isSelected();
            animal = new Bird(name, age, canFly);
        }

        if (animal != null) {
            animalList.add(animal);
            displayArea.append(animal.getInfo() + "\n" + animal.makeSound() + "\n\n");
        }
    }

    public static void main(String[] args) {
        new ZooFrame();
    }
}
