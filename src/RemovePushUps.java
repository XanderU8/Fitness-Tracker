import javax.swing.*;
import java.awt.*;

public class RemovePushUps extends JPanel {
    public RemovePushUps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "push-ups", "Push-Ups", true), BorderLayout.CENTER);
    }
}
