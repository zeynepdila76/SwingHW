import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ProjectFormPanel extends JPanel {

    private final JTextField projectNameField = new JTextField();
    private final JTextField teamLeaderField = new JTextField();
    private final JComboBox<String> teamSizeCombo =
            new JComboBox<>(new String[]{"1–3", "4–6", "7–10", "10+"});
    private final JComboBox<String> projectTypeCombo =
            new JComboBox<>(new String[]{"Web", "Mobile", "Desktop", "API"});
    private final JTextField startDateField = new JTextField(); // DD/MM/YYYY

    private final JButton saveButton = new JButton("Save");
    private final JButton clearButton = new JButton("Clear");

    public ProjectFormPanel() {
        setLayout(new GridLayout(6, 2, 10, 10));

        add(new JLabel("Project Name"));
        add(projectNameField);

        add(new JLabel("Team Leader"));
        add(teamLeaderField);

        add(new JLabel("Team Size"));
        add(teamSizeCombo);

        add(new JLabel("Project Type"));
        add(projectTypeCombo);

        add(new JLabel("Start Date (DD/MM/YYYY)"));
        add(startDateField);

        add(saveButton);
        add(clearButton);

        saveButton.addActionListener(this::handleSave);
        clearButton.addActionListener(e -> clearForm());
    }

    private void handleSave(ActionEvent e) {
        String projectName = projectNameField.getText().trim();
        String teamLeader = teamLeaderField.getText().trim();
        String startDate = startDateField.getText().trim();

        if (projectName.isEmpty() || teamLeader.isEmpty() || startDate.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields before saving.",
                    "Validation Error",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        String teamSize = (String) teamSizeCombo.getSelectedItem();
        String projectType = (String) projectTypeCombo.getSelectedItem();

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String entry =
                "=== Project Entry ===\n" +
                        "Project Name : " + projectName + "\n" +
                        "Team Leader : " + teamLeader + "\n" +
                        "Team Size : " + teamSize + "\n" +
                        "Project Type : " + projectType + "\n" +
                        "Start Date : " + startDate + "\n" +
                        "Record Time : " + now.format(fmt) + "\n" +
                        "====================\n";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("projects.txt", true))) {
            writer.write(entry);
            writer.newLine();

            JOptionPane.showMessageDialog(
                    this,
                    "Project saved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error writing to file: " + ex.getMessage(),
                    "File Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void clearForm() {
        projectNameField.setText("");
        teamLeaderField.setText("");
        startDateField.setText("");

        teamSizeCombo.setSelectedIndex(0);
        projectTypeCombo.setSelectedIndex(0);
    }
}