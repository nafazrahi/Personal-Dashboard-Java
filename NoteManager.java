import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class NoteManager {
    private ArrayList<String> notes;
    private JPanel panel;
    private JList<String> noteList;
    private JButton addButton, deleteButton;

    public NoteManager() {
        this("Notes");
    }

    public NoteManager(String title) {
        notes = new ArrayList<>();
        initUI();
    }

    private void initUI() {
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        noteList = new JList<>();
        panel.add(new JScrollPane(noteList));

        addButton = new JButton("Add Note");
        deleteButton = new JButton("Delete Note");

        JPanel btnPanel = new JPanel();
        btnPanel.add(addButton);
        btnPanel.add(deleteButton);
        panel.add(btnPanel);

        addButton.addActionListener(e -> {
            String note = JOptionPane.showInputDialog("Enter a note:");
            if (note != null && !note.isEmpty()) {
                notes.add(note);
                noteList.setListData(notes.toArray(new String[0]));
            }
        });

        deleteButton.addActionListener(e -> {
            int index = noteList.getSelectedIndex();
            if (index >= 0) {
                notes.remove(index);
                noteList.setListData(notes.toArray(new String[0]));
            }
        });
    }

    public JPanel getPanel() {
        return panel;
    }
}



