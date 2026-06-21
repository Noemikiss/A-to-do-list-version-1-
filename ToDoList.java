import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.File;
import java.util.Scanner;

public class ToDoList {

    private List<String> tasks = new ArrayList<>();
    private JTextArea taskArea; // Declare taskArea as a class member
    

    public ToDoList() {

        loadTasksFromFile();

        // Frame (Swing version)
        JFrame frame = new JFrame("To-Do List");

        // Input field (Swing)
        JTextField taskField = new JTextField(20);

        // Panel (Swing)
        JPanel panel = new JPanel();

        // Buttons (Swing)
        JButton addButton = new JButton("Add Task");
        JButton removeButton = new JButton("Remove Task");
        JButton showList = new JButton("Show to-do-list");
        taskArea = new JTextArea(10, 20);
        JScrollPane scrollPane = new JScrollPane(taskArea);

        // Add components
        panel.add(taskField);
        panel.add(addButton);
        panel.add(removeButton);
        panel.add(showList);
        panel.add(scrollPane);

        // Frame setup
        frame.add(panel);
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // Taskarea setup
        taskArea.setEditable(false); // user can't type in it


        // Button action
        addButton.addActionListener(e -> {
            String task = taskField.getText();

            if (!task.isEmpty()) {
                tasks.add(task);
                saveTasksToFile();
                System.out.println("Task added: " + task);
                taskField.setText("");
                showList(); // Update the task area after adding
            } else {
                System.out.println("No task entered");
            }
        });

        removeButton.addActionListener(e -> {
            String task = taskField.getText();

            if (tasks.remove(task)) {
                saveTasksToFile();
                System.out.println("Task removed: " + task);
                taskField.setText("");
                showList(); // Update the task area after removal
            } else {
                System.out.println("Task not found: " + task);
            }
        });

        showList.addActionListener(e -> {
            showList();
        });


    }



    public static void main(String[] args) {
        new ToDoList();
    }

    private void saveTasksToFile() {
    try (PrintWriter writer = new PrintWriter("tasks.txt")) {
        for (String task : tasks) {
            writer.println(task);
        }
    } catch (IOException e) {
        System.out.println("Error saving file: " + e.getMessage());
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
}

private void loadTasksFromFile() {
    try {
        File file = new File("tasks.txt");
        if (file.exists()) {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                tasks.add(scanner.nextLine());
            }
            scanner.close();
        }
    } catch (Exception e) {
        System.out.println("Error loading file: " + e.getMessage());
    }
}

public void showList() {

    StringBuilder sb = new StringBuilder();
            sb.append("Current tasks:\n");
            
            for (String task : tasks) {
                sb.append(task).append("\n");
            }
            
            taskArea.setText(sb.toString());

}

}
