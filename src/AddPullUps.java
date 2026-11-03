import javax.swing.*;
import java.awt.*;

public class AddPullUps extends JPanel {
    public AddPullUps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "pull-ups", "Pull-Ups", false), BorderLayout.CENTER);
    }
}
