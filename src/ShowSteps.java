import javax.swing.*;
import java.awt.*;

public class ShowSteps extends JPanel {
    public ShowSteps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        Object[][] rows = {
                {"Monday", 25000}, {"Tuesday", 12000}, {"Wednesday", 15600}, {"Thursday", 9200}, {"Friday", 25300}, {"Saturday", 5400}, {"Sunday", 3502}
        };
        add(UiTheme.history(cards, container, "Steps history", "Running",
                rows, new String[]{"Day", "Steps"}), BorderLayout.CENTER);
    }
}
