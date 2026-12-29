import controller.ControllerAnimale;
import controller.ControllerProgramari;
import service.Clinica;
import ui.FereastraAnimale;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Clinica clinica = new Clinica();
            FereastraAnimale view = new FereastraAnimale();
            new ControllerAnimale(clinica, view);
            ControllerProgramari programari =
                    new ControllerProgramari(clinica, view.panouProgramari);
            view.taburi.addChangeListener(e -> programari.actualizeaza());
            view.setVisible(true);
        });
    }
}