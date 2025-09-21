import javax.swing.Timer;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.util.ArrayList;

public class TimerFeature {
    private int duration;
    private Timer timer;
    private int remaining;
    private ArrayList<ChangeListener> listeners;

    public TimerFeature() {
        this(60); 
    }

    public TimerFeature(int durationInSeconds) {
        this.duration = durationInSeconds;
        this.remaining = durationInSeconds;
        this.listeners = new ArrayList<>();

        timer = new Timer(1000, e -> {
            remaining--;
            notifyListeners();
            if (remaining <= 0) {
                timer.stop();
            }
        });
    }

    public void start() {
        if (timer != null && timer.isRunning()) {
            return;
        }
        timer.start();
    }

    public void stop() {
        if (timer != null) {
            timer.stop();
        }
    }

    public void reset() {
        stop();
        remaining = duration;
        notifyListeners();
    }

    public void addTime(int minutes) {
        remaining += minutes * 60;
        notifyListeners();
    }

    public String getFormattedTime() {
        int minutes = remaining / 60;
        int seconds = remaining % 60;
        return String.format("Time: %02d:%02d", minutes, seconds);
    }

    public void addChangeListener(ChangeListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (ChangeListener listener : listeners) {
            listener.stateChanged(new ChangeEvent(this));
        }
    }
}



