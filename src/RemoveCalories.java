import javax.swing.*;
import java.awt.*;

public class RemoveCalories extends JPanel {
    public RemoveCalories(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "calories", "Calories", true), BorderLayout.CENTER);
    }
}
