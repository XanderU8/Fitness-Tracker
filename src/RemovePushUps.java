import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;

public class RemovePushUps extends JPanel {
    public RemovePushUps(CardLayout cardLayout, JPanel container, int[] pushUpsPerWeek) {

        setLayout(new BorderLayout());

        JPanel panelForTitle = new JPanel(new BorderLayout());
        panelForTitle.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JPanel panelForExitButton = new JPanel();
        panelForExitButton.setLayout(new GridLayout(1, 1));
        panelForExitButton.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JPanel panelForComboBox = new JPanel();
        panelForComboBox.setLayout(new GridLayout(1, 1));
        panelForComboBox.setBorder(BorderFactory.createEmptyBorder(200, 120, 80, 120));

        JPanel panelForConfirmButton = new JPanel();
        panelForConfirmButton.setLayout(new GridLayout(1, 1));
        panelForConfirmButton.setBorder(BorderFactory.createEmptyBorder(0, 210, 95, 210));

        JLabel removePushUpsTittle = new JLabel("REMOVE Push-Ups");
        removePushUpsTittle.setHorizontalAlignment(SwingConstants.CENTER);
        removePushUpsTittle.setFont(new Font("Arial", Font.BOLD, 50));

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

            String day = days.getSelectedItem().toString();

            if (day.equalsIgnoreCase("Choose a day...")) {
                JOptionPane.showMessageDialog(this, "Please choose a day!");
                return;
            }

            String question = JOptionPane.showInputDialog("How many Push-Ups would you like to remove?");

            try {

                int removePushUps = Integer.parseInt(question);

                if (day.equalsIgnoreCase("Monday")) {
                    pushUpsPerWeek[0] -= removePushUps;
                } else if (day.equalsIgnoreCase("Tuesday")) {
                    pushUpsPerWeek[1] -= removePushUps;
                } else if (day.equalsIgnoreCase("Wednesday")) {
                    pushUpsPerWeek[2] -= removePushUps;
                } else if (day.equalsIgnoreCase("Thursday")) {
                    pushUpsPerWeek[3] -= removePushUps;
                } else if (day.equalsIgnoreCase("Friday")) {
                    pushUpsPerWeek[4] -= removePushUps;
                } else if (day.equalsIgnoreCase("Saturday")) {
                    pushUpsPerWeek[5] -= removePushUps;
                } else if (day.equalsIgnoreCase("Sunday")) {
                    pushUpsPerWeek[6] -= removePushUps;
                }

                JOptionPane.showMessageDialog(this, "Great!!! You removed: " + removePushUps + " Push-Ups");

            } catch (NumberFormatException exception) {
                JOptionPane.showMessageDialog(this, "Please write Push-Ups amount!");
            }
        });

        JButton exitButton = new JButton("Back>");
        exitButton.setBackground(Color.decode("#C19875"));
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.putClientProperty("JButton.buttonType", "roundRect");
        exitButton.setPreferredSize(new Dimension(60, 60));
        exitButton.setMargin(new Insets(0, 0, 0, 0));
        exitButton.addActionListener(event -> {
            cardLayout.show(container, "Push-Ups");
        });

        panelForExitButton.add(exitButton);

        panelForTitle.add(panelForExitButton, BorderLayout.WEST);
        panelForTitle.add(removePushUpsTittle, BorderLayout.NORTH);

        panelForComboBox.add(days);
        panelForConfirmButton.add(confirmButton);

        add(panelForTitle, BorderLayout.NORTH);
        add(panelForComboBox, BorderLayout.CENTER);
        add(panelForConfirmButton, BorderLayout.SOUTH);

        setVisible(true);
    }
}
