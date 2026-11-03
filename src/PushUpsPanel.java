import javax.swing.*;
import java.awt.*;

public class PushUpsPanel extends JPanel {
    public PushUpsPanel(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.category(cards, container,
                "Push-ups", "Build strength, one rep at a time.", "Add Push-Ups", "Remove Push-Ups", "Show Push-Ups Information", null), BorderLayout.CENTER);
    }
}



