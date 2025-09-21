import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class HabitTracker {
    private ArrayList<Habit> habits;
    private JPanel panel;
    private JList<Habit> habitList;
    private JButton addButton, markButton, resetButton;

    public HabitTracker() {
        this("Habits");
    }

    public HabitTracker(String title) {
        habits = new ArrayList<>();
        initUI();
    }

    private void initUI() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        habitList = new JList<>();
        panel.add(new JScrollPane(habitList));

        addButton = new JButton("Add Habit");
        markButton = new JButton("Mark Completed");
        resetButton = new JButton("Reset Day");

        JPanel btnPanel = new JPanel();
        btnPanel.add(addButton);
        btnPanel.add(markButton);
        btnPanel.add(resetButton);
        panel.add(btnPanel);

        addButton.addActionListener(e -> {
            String nameInput = JOptionPane.showInputDialog("Enter habit name:");
            if (nameInput != null && !nameInput.isEmpty()) {
                habits.add(new Habit(nameInput));
                habitList.setListData(habits.toArray(new Habit[0]));
            }
        });

        markButton.addActionListener(e -> {
            int index = habitList.getSelectedIndex();
            if (index >= 0) {
                habits.get(index).markCompleted();
                habitList.setListData(habits.toArray(new Habit[0]));
            }
        });

        resetButton.addActionListener(e -> {
            for (Habit h : habits) {
                h.resetDay();
            }
            habitList.setListData(habits.toArray(new Habit[0]));
        });
    }

    public JPanel getPanel() {
        return panel;
    }
}




