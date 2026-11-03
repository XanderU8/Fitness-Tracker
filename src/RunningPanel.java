import javax.swing.*;
import java.awt.*;

public class RunningPanel extends JPanel {
    public RunningPanel(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.category(cards, container,
                "Steps", "Every step is part of your progress.", "Add steps", "Remove steps", "Show steps", null), BorderLayout.CENTER);
    }
}
