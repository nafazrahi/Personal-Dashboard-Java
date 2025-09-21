import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TaskManager {
    private ArrayList<Task> tasks;
    private JPanel panel;
    private JList<Task> taskList;
    private JButton addButton, deleteButton, doneButton;

    public TaskManager() {
        this("Tasks");
    }

    public TaskManager(String title) {
        tasks = new ArrayList<>();
        initUI();
    }

    private void initUI() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        taskList = new JList<>();
        panel.add(new JScrollPane(taskList));

        addButton = new JButton("Add Task");
        deleteButton = new JButton("Delete Task");
        doneButton = new JButton("Mark Done");

        JPanel btnPanel = new JPanel();
        btnPanel.add(addButton);
        btnPanel.add(deleteButton);
        btnPanel.add(doneButton);

        panel.add(btnPanel);

        addButton.addActionListener(e -> {
            String title = JOptionPane.showInputDialog("Enter task title:");
            if (title != null && !title.isEmpty()) {
                tasks.add(new Task(title, LocalDate.now())); 
                taskList.setListData(tasks.toArray(new Task[0]));
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }
}

