import javax.swing.*;
import java.awt.*;

public class PullUpsPanel extends JPanel {
    public PullUpsPanel(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.category(cards, container,
                "Pull-ups", "Track the work behind every stronger rep.", "Add Pull-Ups", "Remove Pull-Ups", "Show Pull-Ups Information", null), BorderLayout.CENTER);
    }
}
