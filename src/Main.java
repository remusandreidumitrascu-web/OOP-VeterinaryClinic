import controller.ControllerAnimale;
import service.Clinica;
import ui.FereastraAnimale;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FereastraAnimale view = new FereastraAnimale();
            new ControllerAnimale(new Clinica(), view);
            view.setVisible(true);
        });
    }
}

