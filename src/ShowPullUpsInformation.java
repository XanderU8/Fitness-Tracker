import javax.swing.*;
import java.awt.*;

public class ShowPullUpsInformation extends JPanel {
    public ShowPullUpsInformation(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        Object[][] rows = {
                {"Monday", 250}, {"Tuesday", 12}, {"Wednesday", 15}, {"Thursday", 9}, {"Friday", 23}, {"Saturday", 54}, {"Sunday", 35}
        };
        add(UiTheme.history(cards, container, "Pull-ups history", "Pull-Ups",
                rows, new String[]{"Day", "Pull-ups"}), BorderLayout.CENTER);
    }
}
