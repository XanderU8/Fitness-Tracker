import javax.swing.*;
import java.awt.*;

public class ShowCaloriesInfo extends JPanel {
    public ShowCaloriesInfo(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        Object[][] rows = {
                {"Monday", 2500}, {"Tuesday", 1200}, {"Wednesday", 1560}, {"Thursday", 9200}, {"Friday", 2530}, {"Saturday", 5400}, {"Sunday", 3502}
        };
        add(UiTheme.history(cards, container, "Calories history", "Calories",
                rows, new String[]{"Day", "Calories"}), BorderLayout.CENTER);
    }
}
