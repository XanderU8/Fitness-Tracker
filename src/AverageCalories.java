import javax.swing.*;
import java.awt.*;

public class AverageCalories extends JPanel {
    public AverageCalories(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        JPanel page = UiTheme.page("Daily calorie average", "A clearer picture of your nutrition.");
        JPanel content = UiTheme.stack();
        JPanel card = UiTheme.card();
        card.add(UiTheme.label("No average available yet", 21, Font.BOLD, UiTheme.TEXT), BorderLayout.NORTH);
        card.add(UiTheme.label("Daily averages will be available once entry saving is connected.",
                13, Font.PLAIN, UiTheme.MUTED), BorderLayout.CENTER);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        content.add(card);
        content.add(Box.createVerticalStrut(20));
        content.add(UiTheme.link("Back to calories", cards, container, "Calories", false));
        content.add(Box.createVerticalGlue());
        page.add(content, BorderLayout.CENTER);
        add(page, BorderLayout.CENTER);
    }
}
