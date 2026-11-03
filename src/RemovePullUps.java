import javax.swing.*;
import java.awt.*;

public class RemovePullUps extends JPanel {
    public RemovePullUps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "pull-ups", "Pull-Ups", true), BorderLayout.CENTER);
    }
}
