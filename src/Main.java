import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            UiTheme.install();
            JFrame window = new JFrame("Fitness Tracker");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(createContent());
            window.setMinimumSize(new Dimension(960, 720));
            window.setSize(1180, 820);
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }

    public static JPanel createContent() {
        CardLayout cards = new CardLayout();
        JPanel container = new JPanel(cards);
        Map<String, JButton> navigation = new LinkedHashMap<>();
        JPanel sidebar = new JPanel();
        sidebar.setBackground(UiTheme.SIDEBAR);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(36, 20, 28, 20));
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.add(UiTheme.label("FITNESS /", 23, Font.BOLD, Color.WHITE));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(UiTheme.label("A little stronger, every day.", 12, Font.PLAIN, UiTheme.SIDEBAR_TEXT));
        sidebar.add(Box.createVerticalStrut(52));
        sidebar.add(UiTheme.label("YOUR WORKSPACE", 10, Font.BOLD, UiTheme.SIDEBAR_TEXT));
        sidebar.add(Box.createVerticalStrut(16));
        String[][] links = {{"Main", "Overview"}, {"Push-Ups", "Push-ups"},
                {"Pull-Ups", "Pull-ups"}, {"Calories", "Calories"}, {"Running", "Steps"}};
        for (String[] link : links) {
            JButton button = UiTheme.button(link[1], false);
            button.setHorizontalAlignment(SwingConstants.LEFT);
            button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
            button.addActionListener(event -> cards.show(container, link[0]));
            navigation.put(link[0], button);
            sidebar.add(button);
            sidebar.add(Box.createVerticalStrut(8));
        }
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(UiTheme.label("ONE WEEK AT A TIME", 10, Font.BOLD, UiTheme.SIDEBAR_TEXT));
        sidebar.add(Box.createVerticalStrut(9));
        sidebar.add(UiTheme.label("Build your own momentum.", 12, Font.PLAIN, UiTheme.SIDEBAR_TEXT));

        addScreen(container, "Main", new DashBoardPanel(cards, container), "Main", navigation);
        addScreen(container, "Push-Ups", new PushUpsPanel(cards, container), "Push-Ups", navigation);
        addScreen(container, "Pull-Ups", new PullUpsPanel(cards, container), "Pull-Ups", navigation);
        addScreen(container, "Calories", new CaloriesPanel(cards, container), "Calories", navigation);
        addScreen(container, "Running", new RunningPanel(cards, container), "Running", navigation);
        addScreen(container, "Add Push-Ups", new AddPushUps(cards, container), "Push-Ups", navigation);
        addScreen(container, "Remove Push-Ups", new RemovePushUps(cards, container), "Push-Ups", navigation);
        addScreen(container, "Show Push-Ups Information", new ShowPushUpsInformation(cards, container), "Push-Ups", navigation);
        addScreen(container, "Add Pull-Ups", new AddPullUps(cards, container), "Pull-Ups", navigation);
        addScreen(container, "Remove Pull-Ups", new RemovePullUps(cards, container), "Pull-Ups", navigation);
        addScreen(container, "Show Pull-Ups Information", new ShowPullUpsInformation(cards, container), "Pull-Ups", navigation);
        addScreen(container, "Add calories", new AddCalories(cards, container), "Calories", navigation);
        addScreen(container, "Remove calories", new RemoveCalories(cards, container), "Calories", navigation);
        addScreen(container, "Show calories information", new ShowCaloriesInfo(cards, container), "Calories", navigation);
        addScreen(container, "Average calories", new AverageCalories(cards, container), "Calories", navigation);
        addScreen(container, "Add steps", new AddSteps(cards, container), "Running", navigation);
        addScreen(container, "Remove steps", new RemoveSteps(cards, container), "Running", navigation);
        addScreen(container, "Show steps", new ShowSteps(cards, container), "Running", navigation);
        JPanel shell = new JPanel(new BorderLayout());
        shell.add(sidebar, BorderLayout.WEST);
        shell.add(container, BorderLayout.CENTER);
        cards.show(container, "Main");
        UiTheme.selectNavigation(navigation, "Main");
        return shell;
    }

    private static void addScreen(JPanel container, String route, JPanel screen, String section,
                                  Map<String, JButton> navigation) {
        screen.setName(route);
        screen.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent event) {
                UiTheme.selectNavigation(navigation, section);
            }
        });
        container.add(screen, route);
    }
}
