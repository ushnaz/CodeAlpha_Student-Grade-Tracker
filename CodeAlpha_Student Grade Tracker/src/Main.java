import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class StudentGradeTracker extends JFrame {

    private JTextField nameField, gradeField;
    private JTextArea reportArea;
    private JButton addButton, reportButton, clearButton;
    private String[] studentNames = new String[50]; // arrays to store names
    private double[] studentGrades = new double[50]; // arrays to store grades
    private int studentCount = 0;

    public StudentGradeTracker() {
        setTitle("Student Grade Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        // Top Panel – Inputs
        JPanel inputPanel = new JPanel(new GridLayout(3,2,10,10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Info"));

        inputPanel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Grade:"));
        gradeField = new JTextField();
        inputPanel.add(gradeField);

        addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        clearButton = new JButton("Clear Fields");
        inputPanel.add(clearButton);

        add(inputPanel, BorderLayout.NORTH);

        // Center Panel – Report
        reportArea = new JTextArea();
        reportArea.setEditable(false);
        reportArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(reportArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Summary Report"));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel – Show Report
        JPanel bottomPanel = new JPanel();
        reportButton = new JButton("Generate Report");
        bottomPanel.add(reportButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Button Actions
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                addStudent();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                gradeField.setText("");
            }
        });

        reportButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateReport();
            }
        });

        // Make GUI colorful
        inputPanel.setBackground(new Color(204, 229, 255));
        bottomPanel.setBackground(new Color(255, 229, 204));
        reportArea.setBackground(new Color(245, 245, 245));
    }

    private void addStudent() {
        String name = nameField.getText();
        String gradeText = gradeField.getText();
        if (name.isEmpty() || gradeText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both name and grade.");
            return;
        }
        try {
            double grade = Double.parseDouble(gradeText);
            if (studentCount < studentNames.length) {
                studentNames[studentCount] = name;
                studentGrades[studentCount] = grade;
                studentCount++;
                JOptionPane.showMessageDialog(this, "Student added successfully!");
                nameField.setText("");
                gradeField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Maximum students reached.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for grade.");
        }
    }

    private void generateReport() {
        if (studentCount == 0) {
            reportArea.setText("No student data available.");
            return;
        }
        double total = 0;
        double highest = studentGrades[0];
        double lowest = studentGrades[0];

        reportArea.setText("Name\tGrade\n--------------------\n");
        for (int i = 0; i < studentCount; i++) {
            reportArea.append(studentNames[i] + "\t" + studentGrades[i] + "\n");
            total += studentGrades[i];
            if (studentGrades[i] > highest) highest = studentGrades[i];
            if (studentGrades[i] < lowest) lowest = studentGrades[i];
        }

        double average = total / studentCount;
        reportArea.append("\nAverage Grade: " + average);
        reportArea.append("\nHighest Grade: " + highest);
        reportArea.append("\nLowest Grade: " + lowest);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new StudentGradeTracker().setVisible(true);
            }
        });
    }
}

