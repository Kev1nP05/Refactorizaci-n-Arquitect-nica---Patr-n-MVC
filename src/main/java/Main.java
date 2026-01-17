import Controller.GradeController;
import Model.GradeManager;
import View.MainFrame;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            GradeManager model = new GradeManager();
            MainFrame view = new MainFrame();

            new GradeController(model, view);
            view.setVisible(true);
        });
    }
}