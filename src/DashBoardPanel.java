import javax.swing.*;
import java.awt.*;
import java.text.NumberFormat;

public class DashBoardPanel extends JPanel {
    public DashBoardPanel(CardLayout cards, JPanel container) {
        setLayout(new BorderLayout());
        JPanel page = UiTheme.page("Your week, in motion.", "A little effort today. A stronger you tomorrow.");
        JPanel content = new JPanel(new BorderLayout(0, 24));
        content.setOpaque(false);
        Object[][] data = {
                {"Monday", 20, 12, 2000, 3000}, {"Tuesday", 25, 28, 1500, 4500},
                {"Wednesday", 30, 10, 3500, 5000}, {"Thursday", 50, 23, 3020, 3500},
                {"Friday", 80, 50, 4000, 2000}, {"Saturday", 75, 45, 3800, 2300},
                {"Sunday", 30, 15, 1800, 3500}
        };
        String[] metrics = {"Push-ups", "Pull-ups", "Steps", "Calories"};
        String[] routes = {"Push-Ups", "Pull-Ups", "Running", "Calories"};
        String[] units = {"reps this week", "reps this week", "steps this week", "kcal this week"};
        JPanel summaries = new JPanel(new GridLayout(1, 4, 12, 0));
        summaries.setOpaque(false);
        for (int i = 0; i < metrics.length; i++) {
            int total = 0;
            for (Object[] day : data) total += (Integer) day[i + 1];
            JPanel card = UiTheme.card();
            card.setBorder(BorderFactory.createEmptyBorder(18, 16, 18, 16));
            JPanel labels = UiTheme.stack();
            labels.add(UiTheme.label(metrics[i].toUpperCase(java.util.Locale.ROOT), 10, Font.BOLD, UiTheme.MUTED));
            labels.add(Box.createVerticalStrut(14));
            labels.add(UiTheme.label(NumberFormat.getIntegerInstance().format(total), 27, Font.BOLD, UiTheme.TEXT));
            labels.add(Box.createVerticalStrut(5));
            labels.add(UiTheme.label(units[i], 11, Font.PLAIN, UiTheme.MUTED));
            card.add(labels, BorderLayout.CENTER);
            card.add(UiTheme.link("Manage", cards, container, routes[i], false), BorderLayout.SOUTH);
            summaries.add(card);
        }
        content.add(summaries, BorderLayout.NORTH);
        JPanel activity = UiTheme.card();
        JPanel heading = new JPanel(new BorderLayout());
        heading.setOpaque(false);
        heading.add(UiTheme.label("Weekly activity", 19, Font.BOLD, UiTheme.TEXT), BorderLayout.WEST);
        heading.add(UiTheme.label("MON — SUN", 10, Font.BOLD, UiTheme.MUTED), BorderLayout.EAST);
        activity.add(heading, BorderLayout.NORTH);
        activity.add(UiTheme.table(data, new String[]{"Day", "Push-ups", "Pull-ups", "Steps", "Calories (kcal)"}), BorderLayout.CENTER);
        activity.add(UiTheme.label("Sample data · entry saving is not connected yet", 12, Font.PLAIN, UiTheme.MUTED), BorderLayout.SOUTH);
        content.add(activity, BorderLayout.CENTER);
        page.add(content, BorderLayout.CENTER);
        add(page, BorderLayout.CENTER);
    }
}
