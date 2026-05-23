import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class StudentResultAnalyzer extends JFrame implements ActionListener {

    JLabel title, idLabel, dateLabel, nameLabel;
    JLabel s1Label, s2Label, s3Label, s4Label, s5Label, s6Label;
    JLabel resultLabel;

    JTextField idField, dateField, nameField;
    JTextField s1Field, s2Field, s3Field, s4Field, s5Field, s6Field;

    JButton calculateButton, resetButton, saveButton;

    JTable table;
    DefaultTableModel model;

    StudentResultAnalyzer() {

        // TITLE

        title = new JLabel("SMART STUDENT RESULT ANALYZER");

        title.setBounds(70, 20, 600, 30);

        title.setFont(new Font("Arial", Font.BOLD, 18));

        title.setForeground(Color.CYAN);

        // STUDENT ID

        idLabel = new JLabel("Student ID:");

        idLabel.setBounds(50, 80, 150, 30);

        idLabel.setForeground(Color.WHITE);

        idField = new JTextField();

        idField.setBounds(250, 80, 200, 30);

        idField.setEditable(false);

        int randomId = (int)(Math.random() * 10000);

        idField.setText("SID" + randomId);

        // DATE & TIME

        dateLabel = new JLabel("Date & Time:");

        dateLabel.setBounds(50, 130, 150, 30);

        dateLabel.setForeground(Color.WHITE);

        dateField = new JTextField();

        dateField.setBounds(250, 130, 200, 30);

        dateField.setEditable(false);

        SimpleDateFormat sdf =
                new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

        dateField.setText(sdf.format(new Date()));

        // NAME

        nameLabel = new JLabel("Student Name:");

        nameLabel.setBounds(50, 180, 150, 30);

        nameLabel.setForeground(Color.WHITE);

        nameField = new JTextField();

        nameField.setBounds(250, 180, 200, 30);

        // SUBJECT LABELS

        s1Label = new JLabel("1. JAVA PROGRAMMING:");

        s1Label.setBounds(50, 230, 220, 30);

        s1Label.setForeground(Color.WHITE);

        s2Label = new JLabel("2. DATA STRUCTURES:");

        s2Label.setBounds(50, 280, 220, 30);

        s2Label.setForeground(Color.WHITE);

        s3Label = new JLabel("3. DISCRETE MATHEMATICS:");

        s3Label.setBounds(50, 330, 240, 30);

        s3Label.setForeground(Color.WHITE);

        s4Label = new JLabel("4. OBJECT ORIENTED PROGRAMMING:");

        s4Label.setBounds(50, 380, 300, 30);

        s4Label.setForeground(Color.WHITE);

        s5Label = new JLabel("5. DATABASE MANAGEMENT SYSTEMS:");

        s5Label.setBounds(50, 430, 320, 30);

        s5Label.setForeground(Color.WHITE);

        s6Label = new JLabel("6. OPERATING SYSTEMS:");

        s6Label.setBounds(50, 480, 240, 30);

        s6Label.setForeground(Color.WHITE);

        // TEXT FIELDS

        s1Field = new JTextField();

        s1Field.setBounds(380, 230, 100, 30);

        s2Field = new JTextField();

        s2Field.setBounds(380, 280, 100, 30);

        s3Field = new JTextField();

        s3Field.setBounds(380, 330, 100, 30);

        s4Field = new JTextField();

        s4Field.setBounds(380, 380, 100, 30);

        s5Field = new JTextField();

        s5Field.setBounds(380, 430, 100, 30);

        s6Field = new JTextField();

        s6Field.setBounds(380, 480, 100, 30);

        // BUTTONS

        calculateButton = new JButton("Calculate Result");

        calculateButton.setBounds(80, 560, 170, 40);

        calculateButton.setBackground(Color.GREEN);

        resetButton = new JButton("Reset");

        resetButton.setBounds(280, 560, 120, 40);

        resetButton.setBackground(Color.ORANGE);

        saveButton = new JButton("Save Result");

        saveButton.setBounds(430, 560, 140, 40);

        saveButton.setBackground(Color.CYAN);

        // RESULT LABEL

        resultLabel = new JLabel();

        resultLabel.setBounds(50, 630, 700, 30);

        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));

        resultLabel.setForeground(Color.WHITE);

        // TABLE

        model = new DefaultTableModel();

        model.addColumn("Student ID");
        model.addColumn("Name");
        model.addColumn("Total");
        model.addColumn("Percentage");
        model.addColumn("Grade");
        model.addColumn("Status");

        table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);

        pane.setBounds(50, 680, 620, 150);

        // EVENTS

        calculateButton.addActionListener(this);

        resetButton.addActionListener(this);

        saveButton.addActionListener(this);

        // ADD COMPONENTS

        add(title);

        add(idLabel);
        add(idField);

        add(dateLabel);
        add(dateField);

        add(nameLabel);
        add(nameField);

        add(s1Label);
        add(s2Label);
        add(s3Label);
        add(s4Label);
        add(s5Label);
        add(s6Label);

        add(s1Field);
        add(s2Field);
        add(s3Field);
        add(s4Field);
        add(s5Field);
        add(s6Field);

        add(calculateButton);
        add(resetButton);
        add(saveButton);

        add(resultLabel);
        add(pane);

        // FRAME SETTINGS

        setTitle("Student Result Analyzer");

        setSize(750, 950);

        setLayout(null);

        getContentPane().setBackground(Color.DARK_GRAY);

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {

        // CALCULATE BUTTON

        if (e.getSource() == calculateButton) {

            String name = nameField.getText();

            int s1 = Integer.parseInt(s1Field.getText());
            int s2 = Integer.parseInt(s2Field.getText());
            int s3 = Integer.parseInt(s3Field.getText());
            int s4 = Integer.parseInt(s4Field.getText());
            int s5 = Integer.parseInt(s5Field.getText());
            int s6 = Integer.parseInt(s6Field.getText());

            // VALIDATION

            if (s1 < 0 || s2 < 0 || s3 < 0 ||
                s4 < 0 || s5 < 0 || s6 < 0 ||
                s1 > 100 || s2 > 100 || s3 > 100 ||
                s4 > 100 || s5 > 100 || s6 > 100) {

                JOptionPane.showMessageDialog(this,
                        "Please enter marks between 0 and 100");

                return;
            }

            int total = s1 + s2 + s3 + s4 + s5 + s6;

            double percentage = total / 6.0;

            String grade;
            String status;

            // GRADE

            if (percentage >= 90)
                grade = "A";

            else if (percentage >= 75)
                grade = "B";

            else if (percentage >= 50)
                grade = "C";

            else
                grade = "FAIL";

            // PASS OR FAIL

            if (percentage >= 50)
                status = "PASS";

            else
                status = "FAIL";

            // DISPLAY RESULT

            resultLabel.setText(
                    "Total: " + total +
                    "   Percentage: " + percentage +
                    "%   Grade: " + grade +
                    "   Status: " + status);

            // ADD DATA TO TABLE

            model.addRow(new Object[]{

                    idField.getText(),
                    name,
                    total,
                    percentage + "%",
                    grade,
                    status
            });
        }

        // RESET BUTTON

        if (e.getSource() == resetButton) {

            nameField.setText("");

            s1Field.setText("");
            s2Field.setText("");
            s3Field.setText("");
            s4Field.setText("");
            s5Field.setText("");
            s6Field.setText("");

            resultLabel.setText("");
        }

        // SAVE BUTTON

        if (e.getSource() == saveButton) {

            try {

                FileWriter fw =
                        new FileWriter("StudentResults.txt", true);

                fw.write(

                        "Student ID: " + idField.getText() +
                        "\nName: " + nameField.getText() +
                        "\nDate & Time: " + dateField.getText() +
                        "\n--------------------------------\n"

                );

                fw.close();

                JOptionPane.showMessageDialog(this,
                        "Result Saved Successfully");
            }

            catch(Exception ex) {

                JOptionPane.showMessageDialog(this,
                        "Error Saving File");
            }
        }
    }

    public static void main(String[] args) {

        new StudentResultAnalyzer();
    }
}