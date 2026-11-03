import javax.swing.*;
import java.awt.*;

public class AddSteps extends JPanel {
    public AddSteps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "steps", "Running", false), BorderLayout.CENTER);
    }
}
