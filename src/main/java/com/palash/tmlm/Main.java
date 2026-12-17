package com.palash.tmlm;

import com.palash.tmlm.ui.MainFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
            // Use the default Swing look and feel if the system theme is unavailable.
        }
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
