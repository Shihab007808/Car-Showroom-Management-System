import javax.swing.*;
import java.awt.*;

public class Start {
    public static void main(String[] args) {
        UIManager.put("Panel.background", new Color(140, 181, 117, 255));
        SwingUtilities.invokeLater(() -> new CarShowroomGUI().setVisible(true));
    }
}
