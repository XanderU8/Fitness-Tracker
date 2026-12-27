import javax.swing.*;
import java.awt.*;

public class AddSteps extends JPanel {

    public int[] stepsPerWeek = new int[7];
    public AddSteps(CardLayout cardLayout, JPanel container) {

        setLayout(new BorderLayout());

        JPanel tittlePanel = new JPanel(new BorderLayout());
        tittlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JPanel exitButtonPanel = new JPanel();
        exitButtonPanel.setLayout(new GridLayout(1, 1));
        exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JPanel jComboBoxPanel = new JPanel();
        jComboBoxPanel.setBorder(BorderFactory.createEmptyBorder(200, 120, 80, 120));
        jComboBoxPanel.setLayout(new GridLayout(1, 1));

        JPanel confirmButtonPanel = new JPanel();
        confirmButtonPanel.setLayout(new GridLayout(1, 1));
        confirmButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 210, 95, 210));

        JLabel tittleText = new JLabel("ADD Steps");
        tittleText.setHorizontalAlignment(SwingConstants.CENTER);
        tittleText.setFont(new Font("Arial", Font.BOLD, 50));

        JComboBox<String> days = new JComboBox<>();
        days.setBackground(Color.decode("#F6BE8C"));
        days.setFont(new Font("Arial", Font.BOLD, 32));
        days.putClientProperty("FlatLaf.style", "arc: 50");
        days.addItem("Choose a day...");
        days.addItem("Monday");
        days.addItem("Tuesday");
        days.addItem("Wednesday");
        days.addItem("Thursday");
        days.addItem("Friday");
        days.addItem("Saturday");
        days.addItem("Sunday");

        JButton confirmButton = new JButton("CONFIRM");
        confirmButton.setBackground(Color.decode("#5BC7AD"));
        confirmButton.setFont(new Font("Arial", Font.BOLD, 20));
        confirmButton.putClientProperty("JButton.buttonType", "roundRect");
        confirmButton.addActionListener(event -> {

            String day = (String) days.getSelectedItem();

            if (day.equalsIgnoreCase("Choose a day...")) {
                JOptionPane.showMessageDialog(this, "Please choose a day!");
                return;
            }

            String question = JOptionPane.showInputDialog("How many steps have you done?");

            try {
                int addSteps = Integer.parseInt(question);

                if (day.equalsIgnoreCase("Monday")) {
                    stepsPerWeek[0] += addSteps;
                } else if (day.equalsIgnoreCase("Tuesday")) {
                    stepsPerWeek[1] += addSteps;
                } else if (day.equalsIgnoreCase("Wednesday")) {
                    stepsPerWeek[2] += addSteps;
                } else if (day.equalsIgnoreCase("Thursday")) {
                    stepsPerWeek[3] += addSteps;
                } else if (day.equalsIgnoreCase("Friday")) {
                    stepsPerWeek[4] += addSteps;
                } else if (day.equalsIgnoreCase("Saturday")) {
                    stepsPerWeek[5] += addSteps;
                } else if (day.equalsIgnoreCase("Sunday")) {
                    stepsPerWeek[6] += addSteps;
                }

                JOptionPane.showMessageDialog(this, "Great!!! You added: " + addSteps + " steps");

            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Please write calories amount!");
            }
        });

        JButton exitButton = new JButton("Back>");
        exitButton.setBackground(Color.decode("#C19875"));
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.putClientProperty("JButton.buttonType", "roundRect");
        exitButton.setMargin(new Insets(0, 0, 0, 0));
        exitButton.setPreferredSize(new Dimension(60, 60));
        exitButton.addActionListener(event -> {
            cardLayout.show(container, "Running");
        });

        exitButtonPanel.add(exitButton);

        tittlePanel.add(exitButton, BorderLayout.WEST);
        tittlePanel.add(tittleText, BorderLayout.NORTH);

        jComboBoxPanel.add(days);
        confirmButtonPanel.add(confirmButton);

        add(tittlePanel, BorderLayout.NORTH);
        add(jComboBoxPanel, BorderLayout.CENTER);
        add(confirmButtonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
