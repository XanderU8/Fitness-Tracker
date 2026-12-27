import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class CaloriesPanel extends JPanel {
        public CaloriesPanel(CardLayout cardLayout, JPanel container) {


                setLayout(new BorderLayout());

                JPanel titlePanel = new JPanel(new BorderLayout());
                titlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

                JPanel buttonPanel = new JPanel();
                buttonPanel.setLayout(new GridLayout(3, 1, 0, 50));
                buttonPanel.setBorder(BorderFactory.createEmptyBorder(90, 260, 90, 260));

                JPanel exitPanel = new JPanel();
                exitPanel.setLayout(new GridLayout(1, 1));
                exitPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

                JLabel caloriesTittle = new JLabel("CALORIES Menu");
                caloriesTittle.setFont(new Font("Arial", Font.BOLD, 30));
                caloriesTittle.setHorizontalAlignment(SwingConstants.CENTER);

                JButton addCaloriesButton = new JButton("Add calories");
                addCaloriesButton.setBackground(Color.decode("#E15A09"));
                addCaloriesButton.setFont(new Font("Arial", Font.BOLD, 38));
                addCaloriesButton.putClientProperty("JButton.buttonType", "roundRect");
                addCaloriesButton.addActionListener(event -> {
                        cardLayout.show(container, "Add calories");
                });

                JButton removeCaloriesButton = new JButton("Remove calories");
                removeCaloriesButton.setBackground(Color.decode("#E15A09"));
                removeCaloriesButton.setFont(new Font("Arial", Font.BOLD, 38));
                removeCaloriesButton.putClientProperty("JButton.buttonType", "roundRect");
                removeCaloriesButton.addActionListener(event -> {
                        cardLayout.show(container, "Remove calories");
                });

                JButton showCaloriesButton = new JButton("Show calories");
                showCaloriesButton.setBackground(Color.decode("#E15A09"));
                showCaloriesButton.setFont(new Font("Arial", Font.BOLD, 38));
                showCaloriesButton.putClientProperty("JButton.buttonType", "roundRect");
                showCaloriesButton.addActionListener(event -> {
                        cardLayout.show(container, "Show calories information");
                });

                JButton exitButton = new JButton("Back>");
                exitButton.setFont(new Font("Arial", Font.BOLD, 12));
                exitButton.setPreferredSize(new Dimension(60, 60));
                exitButton.putClientProperty("JButton.buttonType", "roundRect");
                exitButton.setBackground(Color.decode("#C19875"));
                exitButton.setMargin(new Insets(0, 0, 0, 0));
                exitButton.addActionListener(event -> {
                        cardLayout.show(container, "Main");
                });

                exitPanel.add(exitButton);

                titlePanel.add(exitPanel, BorderLayout.WEST);
                titlePanel.add(caloriesTittle, BorderLayout.NORTH);

                buttonPanel.add(addCaloriesButton);
                buttonPanel.add(removeCaloriesButton);
                buttonPanel.add(showCaloriesButton);

                add(titlePanel, BorderLayout.NORTH);
                add(buttonPanel, BorderLayout.CENTER);

                setVisible(true);
        }
}