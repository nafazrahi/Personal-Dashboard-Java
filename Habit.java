import javax.swing.*;
import java.util.ArrayList;

class Habit {
    private String name;
    private int streak;
    private boolean completedToday;

    public Habit(String name) {
        this.name = name;
        this.streak = 0;
        this.completedToday = false;
    }

    public void markCompleted() {
        if (!completedToday) {
            streak++;
            completedToday = true;
        }
    }

    public void resetDay() {
        completedToday = false;
    }

    public String getName() { return name; }
    public int getStreak() { return streak; }
    public boolean isCompletedToday() { return completedToday; }

    @Override
    public String toString() {
        return name + " - Streak: " + streak + (completedToday ? " (Done today)" : "");
    }
}



