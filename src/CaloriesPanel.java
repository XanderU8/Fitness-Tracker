import javax.swing.*;
import java.awt.*;

public class CaloriesPanel extends JPanel {
    public CaloriesPanel(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.category(cards, container,
                "Calories", "Keep a clear view of your daily nutrition.", "Add calories", "Remove calories", "Show calories information", "Average calories"), BorderLayout.CENTER);
    }
}
