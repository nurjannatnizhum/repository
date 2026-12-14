
package main;

import javax.swing.SwingUtilities;
import ui.BloodBankGUI;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                BloodBankGUI gui = new BloodBankGUI();
                gui.setVisible(true);
            }
        });
    }
}



