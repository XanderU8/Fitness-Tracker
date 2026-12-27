import javax.swing.*;
import java.awt.*;

public class RemovePullUps extends JPanel {
    public RemovePullUps(CardLayout cardLayout, JPanel container, int[] pullUpsPerWeek) {

        setLayout(new BorderLayout());

        JPanel tittlePanel = new JPanel(new BorderLayout());
        tittlePanel.setLayout(new BorderLayout());
        tittlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JPanel exitButtonPanel = new JPanel();
        exitButtonPanel.setLayout(new GridLayout(1, 1));
        exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JPanel comboBoxDaysPanel = new JPanel();
        comboBoxDaysPanel.setLayout(new GridLayout(1, 1));
        comboBoxDaysPanel.setBorder(BorderFactory.createEmptyBorder(200, 120, 80, 120));

        JPanel confirmButtonPanel = new JPanel();
        confirmButtonPanel.setLayout(new GridLayout(1, 1));
        confirmButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 210, 95, 210));

        JLabel removePullUpsTittle = new JLabel("REMOVE Pull-Ups");
        removePullUpsTittle.setHorizontalAlignment(SwingConstants.CENTER);
        removePullUpsTittle.setFont(new Font("Arial", Font.BOLD, 50));

        JComboBox<String> days = new JComboBox<>();
        days.setBackground(Color.decode("#F6BE8C"));
        days.putClientProperty("JButton.buttonType", "roundRect");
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

            String day = days.getSelectedItem().toString();

            if (day.equalsIgnoreCase("Choose a day...")) {
                JOptionPane.showMessageDialog(this, "Please choose a day!");
                return;
            }

            String question = JOptionPane.showInputDialog("How many Pull-Ups would you like to remove?");

            try {
                int removePullUps = Integer.parseInt(question);

                if (day.equalsIgnoreCase("Monday")) {
                    pullUpsPerWeek[0] -= removePullUps;
                } else if (day.equalsIgnoreCase("Tuesday")) {
                    pullUpsPerWeek[1] -= removePullUps;
                } else if (day.equalsIgnoreCase("Wednesday")) {
                    pullUpsPerWeek[2] -= removePullUps;
                } else if (day.equalsIgnoreCase("Thursday")) {
                    pullUpsPerWeek[3] -= removePullUps;
                } else if (day.equalsIgnoreCase("Friday")) {
                    pullUpsPerWeek[4] -= removePullUps;
                } else if (day.equalsIgnoreCase("Saturday")) {
                    pullUpsPerWeek[5] -= removePullUps;
                } else if (day.equalsIgnoreCase("Sunday")) {
                    pullUpsPerWeek[6] -= removePullUps;
                }
                JOptionPane.showMessageDialog(this, "Great!!! You removed: " + removePullUps + " Pull-Ups");

            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Please write Pull-Ups amount!");
            }
        });

        JButton exitButton = new JButton("Back>");
        exitButton.setBackground(Color.decode("#C19875"));
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.putClientProperty("JButton.buttonType", "roundRect");
        exitButton.setPreferredSize(new Dimension(60, 60));
        exitButton.setMargin(new Insets(0, 0, 0, 0));
        exitButton.addActionListener(event -> {
            cardLayout.show(container, "Pull-Ups");
        });

        exitButtonPanel.add(exitButton);

        tittlePanel.add(exitButtonPanel, BorderLayout.WEST);
        tittlePanel.add(removePullUpsTittle, BorderLayout.NORTH);

        comboBoxDaysPanel.add(days);
        confirmButtonPanel.add(confirmButton);

        add(tittlePanel, BorderLayout.NORTH);
        add(comboBoxDaysPanel, BorderLayout.CENTER);
        add(confirmButtonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
