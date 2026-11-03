import javax.swing.*;
import java.awt.*;

public class AddPushUps extends JPanel {
    public int[] pushUps = new int[7];

    public void addPushUps_days() {
        // Entry persistence has not been implemented yet.
    }

    public AddPushUps(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        add(UiTheme.entryForm(cards, container, "push-ups", "Push-Ups", false), BorderLayout.CENTER);
    }
}
