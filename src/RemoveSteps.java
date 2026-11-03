import javax.swing.*;
import java.awt.*;

public class RemoveSteps extends JPanel {
    public RemoveSteps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "steps", "Running", true), BorderLayout.CENTER);
    }
}
