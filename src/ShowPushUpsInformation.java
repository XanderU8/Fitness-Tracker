import javax.swing.*;
import java.awt.*;

public class ShowPushUpsInformation extends JPanel {
    public ShowPushUpsInformation(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        Object[][] rows = {
                {"Monday", 25000}, {"Tuesday", 12000}, {"Wednesday", 15600}, {"Thursday", 9200}, {"Friday", 25300}, {"Saturday", 5400}, {"Sunday", 3502}
        };
        add(UiTheme.history(cards, container, "Push-ups history", "Push-Ups",
                rows, new String[]{"Day", "Push-ups"}), BorderLayout.CENTER);
    }
}
