import javax.swing.*;
import java.awt.*;

public class RunningPanel extends JPanel {
    public RunningPanel(CardLayout cardLayout, JPanel container) {

        setLayout(new BorderLayout());

        JPanel tittlePanel = new JPanel(new BorderLayout());
        tittlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JPanel exitButtonPanel = new JPanel();
        exitButtonPanel.setLayout(new GridLayout(1, 1));
        exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JLabel tittleSteps = new JLabel("STEPS Menu");
        tittleSteps.setHorizontalAlignment(SwingConstants.CENTER);
        tittleSteps.setFont(new Font("Arial", Font.BOLD, 30));

        JButton addStepsButton = new JButton("Add Steps");
        addStepsButton.setBackground(Color.decode("#E15A09"));
        addStepsButton.putClientProperty("JButton.buttonType", "roundRect");
        addStepsButton.setFont(new Font("Arial", Font.BOLD, 38));
        addStepsButton.addActionListener(event -> {
            cardLayout.show(container, "Add steps");
        });

        JButton removeSteps = new JButton("Remove Steps");
        removeSteps.setBackground(Color.decode("#E15A09"));
        removeSteps.putClientProperty("JButton.buttonType", "roundRect");
        removeSteps.setFont(new Font("Arial", Font.BOLD, 38));
        removeSteps.addActionListener(event -> {
            cardLayout.show(container, "Remove steps");
        });

        JButton showSteps = new JButton("Show Steps");
        showSteps.setBackground(Color.decode("#E15A09"));
        showSteps.putClientProperty("JButton.buttonType", "roundRect");
        showSteps.setFont(new Font("Arial", Font.BOLD, 38));
        showSteps.addActionListener(event -> {
            cardLayout.show(container, "Show steps");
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

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3, 1, 0, 50));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(90, 260, 90, 260));

        exitButtonPanel.add(exitButton);

        tittlePanel.add(exitButtonPanel, BorderLayout.WEST);
        tittlePanel.add(tittleSteps, BorderLayout.NORTH);

        buttonPanel.add(addStepsButton);
        buttonPanel.add(removeSteps);
        buttonPanel.add(showSteps);

        add(tittlePanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);


        setVisible(true);
    }
}
