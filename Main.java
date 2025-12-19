import javax.swing.SwingUtilities;

public class Main {
	//main.java is starting point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PomodoroTimer());
    }
}

