import javax.swing.*;  //learn and discover with the help
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;


class Student {    //basic student class created

    private String name;
    private int rollNumber;
    private String grade;
    public Student(String name, int rollNumber, String grade) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
    }
    public String getName() { return name; }
    public int getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public void setName(String name) { this.name = name; }
    public void setGrade(String grade) { this.grade = grade; }
    public String toString() {
        return "Roll No: " + rollNumber + ", Name: " + name + ", Grade: " + grade;
    }
}

// Now for the Student Management System
class StudentManagementSystem {
    ArrayList<Student> students = new ArrayList<>();


    void addStudent(Student student) {
        students.add(student);
    }

    void removeStudent(int rollNumber) {
        Student s = searchStudent(rollNumber); //making object of the class
        if (s!= null) {
            students.remove(s);  //JOptionPane.showMessageDialog is used to show a popup message in a GUI program
            JOptionPane.showMessageDialog(null, "✅ Student removed successfully!");
            JOptionPane.showMessageDialog(null, "THANK YOU FOR USING GUI");

        } else {
            JOptionPane.showMessageDialog(null, "❌ Student not found!");
        }
    }

    public Student searchStudent(int rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber()==rollNumber) return s;
        }
        return null;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }
}

// Making to store the data using File handler
class FileHandler {
    private static final String FILE_NAME = "students.txt";
    public static void saveToFile(ArrayList<Student> students) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                bw.write(s.getRollNumber() + "," + s.getName() + "," + s.getGrade());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "❌ Error saving data: " + e.getMessage());
        }
    }

    public static ArrayList<Student> readFromFile() {
        ArrayList<Student> students = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                int roll = Integer.parseInt(parts[0]);
                String name = parts[1];
                String grade = parts[2];
                students.add(new Student(name, roll, grade));
            }
        } catch (IOException e) {
            System.out.println("⚠ No saved data found, starting fresh.");
        }
        return students;
    }
}

// Main class with GUI
public class CodSoft_Task5 extends JFrame {
    private StudentManagementSystem sms = new StudentManagementSystem();
    private JTextArea displayArea;

    public CodSoft_Task5() {
        // Load data
        sms.getStudents().addAll(FileHandler.readFromFile());

        setTitle("Student Management System");
        setSize(800, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Buttons
        JPanel panel = new JPanel();
        JButton addBtn = new JButton("Add Student");
        JButton removeBtn = new JButton("Remove Student");
        JButton searchBtn = new JButton("Search Student");
        JButton displayBtn = new JButton("Display All");
        JButton saveBtn = new JButton("Save & Exit");

        panel.add(addBtn);
        panel.add(removeBtn);
        panel.add(searchBtn);
        panel.add(displayBtn);
        panel.add(saveBtn);

        add(panel, BorderLayout.NORTH);

        // Display area
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Button actions
        addBtn.addActionListener(e -> addStudentDialog());
        removeBtn.addActionListener(e -> removeStudentDialog());
        searchBtn.addActionListener(e -> searchStudentDialog());
        displayBtn.addActionListener(e -> displayStudents());
        saveBtn.addActionListener(e -> {
            FileHandler.saveToFile(sms.getStudents());
            JOptionPane.showMessageDialog(this, "💾 Data saved. Exiting...");
            System.exit(0);
        });
    }

    private void addStudentDialog() {
        try {
            String name = JOptionPane.showInputDialog(this, "Enter Student Name:");
            if (name == null || name.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Name cannot be empty!");
                return;
            }

            String rollStr = JOptionPane.showInputDialog(this, "Enter Roll Number:");
            if (rollStr == null) return;
            int roll = Integer.parseInt(rollStr);

            String grade = JOptionPane.showInputDialog(this, "Enter Grade:");
            if (grade == null || grade.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "⚠ Grade cannot be empty!");
                return;
            }

            sms.addStudent(new Student(name, roll, grade));
            JOptionPane.showMessageDialog(this, "✅ Student added successfully!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠ Invalid Roll Number!");
        }
    }

    private void removeStudentDialog() {
        try {
            String rollStr = JOptionPane.showInputDialog(this, "Enter Roll Number to remove:");
            if (rollStr == null) return;
            int roll = Integer.parseInt(rollStr);
            sms.removeStudent(roll);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠ Invalid Roll Number!");
        }
    }

    private void searchStudentDialog() {
        try {
            String rollStr = JOptionPane.showInputDialog(this, "Enter Roll Number to search:");
            if (rollStr == null) return;
            int roll = Integer.parseInt(rollStr);
            Student s = sms.searchStudent(roll);
            if (s != null) {
                JOptionPane.showMessageDialog(this, s.toString());
            } else {
                JOptionPane.showMessageDialog(this, "❌ Student not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠ Invalid Roll Number!");
        }
    }

    private void displayStudents() {
        displayArea.setText("");
        if (sms.getStudents().isEmpty()) {
            displayArea.append("⚠ No students found!\n");
        } else {
            for (Student s : sms.getStudents()) {
                displayArea.append(s.toString() + "\n");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CodSoft_Task5().setVisible(true);
        });
    }
}
