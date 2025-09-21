import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;


class Task {
    private String title;
    private LocalDate deadline;
    private boolean completed;

    public Task(String title, LocalDate deadline) {
        this.title = title;
        this.deadline = deadline;
        this.completed = false;
    }

    public void markDone() {
        completed = true;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public boolean isCompleted() {
        return completed;
    }

    @Override
    public String toString() {
        return (completed  "[✔] " : "[ ] ") + title + " (due " + deadline + ")";
    }
}
