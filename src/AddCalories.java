import javax.swing.*;
import java.awt.*;

public class AddCalories extends JPanel {
    public AddCalories(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "calories", "Calories", false), BorderLayout.CENTER);
    }
}
