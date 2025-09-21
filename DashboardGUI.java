/*
import javax.swing.*;
import java.awt.*;

public class DashboardGUI extends JFrame {

    public DashboardGUI() {
        // 🔹 Apply global futuristic theme before components are created
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("Button.background", Color.DARK_GRAY);
        UIManager.put("Button.foreground", Color.CYAN);
        UIManager.put("Label.foreground", Color.WHITE);
        UIManager.put("TextField.background", Color.GRAY);
        UIManager.put("TextField.foreground", Color.CYAN);
        UIManager.put("List.background", Color.BLACK);
        UIManager.put("List.foreground", Color.GREEN);
		



        // 🔹 Set frame basics
        setTitle("Productivity Dashboard");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 🔹 Tabs for different features
        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Tasks", new TaskManager().getPanel());
        tabs.addTab("Notes", new NoteManager().getPanel());
        tabs.addTab("Habits", new HabitTracker().getPanel());
        tabs.addTab("Timer ⏱", new TimerFeature().getPanel());

        // 🔹 Customize tab look
        tabs.setBackground(Color.BLACK);
        tabs.setForeground(Color.CYAN);
        tabs.setFont(new Font("Consolas", Font.BOLD, 14));

        add(tabs);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DashboardGUI().setVisible(true);
        });
    }
}


*/


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

public class DashboardGUI extends JFrame {

    public DashboardGUI() {
        UIManager.put("Button.background", new Color(100, 149, 237));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Label.foreground", new Color(30, 30, 30));
        UIManager.put("TextField.background", Color.WHITE);
        UIManager.put("TextField.foreground", new Color(30, 30, 30));

        setTitle("Productivity Dashboard");
        setSize(1280, 840);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        JLabel title = new JLabel("Welcome to your Productivity Dashboard");
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        topPanel.add(title, BorderLayout.WEST);

        JPanel grid = new JPanel(new GridLayout(2, 2, 15, 15));
        grid.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        grid.add(createFeatureBlock("Tasks", new TaskManager().getPanel()));
        grid.add(createFeatureBlock("Notes", new NoteManager().getPanel()));
        grid.add(createFeatureBlock("Habits", new HabitTracker().getPanel()));

        JPanel timerPanel = createTimerBlock();
        grid.add(createFeatureBlock("Timer", timerPanel));

        add(topPanel, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);
    }

    private JPanel createTimerBlock() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        TimerFeature timerLogic = new TimerFeature(60);

        JLabel timerLabel = new JLabel(timerLogic.getFormattedTime());
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        timerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JPanel buttonPanel = new JPanel();
        JButton startButton = new JButton("Start");
        JButton stopButton = new JButton("Stop");
        JButton resetButton = new JButton("Reset");
        JButton plusOneButton = new JButton("+1 Min");
        
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(resetButton);
        buttonPanel.add(plusOneButton);

        panel.add(Box.createVerticalGlue());
        panel.add(timerLabel);
        panel.add(Box.createVerticalStrut(10));
        panel.add(buttonPanel);
        panel.add(Box.createVerticalGlue());

        startButton.addActionListener(e -> timerLogic.start());
        stopButton.addActionListener(e -> timerLogic.stop());
        resetButton.addActionListener(e -> timerLogic.reset());
        plusOneButton.addActionListener(e -> timerLogic.addTime(1));

        timerLogic.addChangeListener(e -> {
            timerLabel.setText(timerLogic.getFormattedTime());
        });

        return panel;
    }

    private JPanel createFeatureBlock(String title, JPanel content) {
        JPanel block = new JPanel(new BorderLayout());
        block.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(new Color(60, 140, 200)),
            title,
            javax.swing.border.TitledBorder.CENTER,
            javax.swing.border.TitledBorder.TOP,
            new Font("Segoe UI", Font.BOLD, 18),
            new Color(100, 149, 237)
        ));
        block.add(content, BorderLayout.CENTER);
        return block;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new DashboardGUI().setVisible(true));
    }
}



