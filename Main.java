import javax.swing.SwingUtilities;

public class Main {
//main is starting point of this
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PomodoroTimer());
    }
}

