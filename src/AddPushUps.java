import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class AddPushUps extends JPanel {

        public int[] pushUpsPerWeek = new int[7];

        public AddPushUps(CardLayout cardLayout, JPanel container) {

                setLayout(new BorderLayout());

                JPanel panelForTitle = new JPanel(new BorderLayout());
                panelForTitle.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

                JPanel panelForJCombo = new JPanel();
                panelForJCombo.setLayout(new GridLayout(1, 1));
                panelForJCombo.setBorder(BorderFactory.createEmptyBorder(200, 120, 45, 120));

                JPanel panelForExit = new JPanel();
                panelForExit.setLayout(new GridLayout(1, 1));
                panelForExit.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

                JPanel confirmButtonPanel = new JPanel();
                confirmButtonPanel.setLayout(new GridLayout(1, 1));
                confirmButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 210, 150,210));


                JLabel tittleAddPushUps = new JLabel("Add PUSH-Ups Menu");
                tittleAddPushUps.setHorizontalAlignment(SwingConstants.CENTER);
                tittleAddPushUps.setFont(new Font("Arial", Font.BOLD, 45));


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


                JButton confirmButton = new JButton("Confirm");
                confirmButton.setBackground(Color.decode("#5BC7AD"));
                confirmButton.setMargin(new Insets(0, 0, 0, 0));
                confirmButton.setFont(new Font("Arial", Font.BOLD, 20));
                confirmButton.putClientProperty("JButton.buttonType", "roundRect");
                confirmButton.addActionListener(event -> {

                        String day = (String) days.getSelectedItem();

                        if (day.equalsIgnoreCase("Choose a day...")) {
                                JOptionPane.showMessageDialog(this, "Please choose a day!");
                                return;
                        }

                        String question = JOptionPane.showInputDialog("How many Push-Ups have you done?");

                        try {
                                int pushUps = Integer.parseInt(question); /// Also das heißt dass diese parseInt nimmt die Wörter und macht in Zahlen

                                if (pushUps <= 0) {
                                        JOptionPane.showMessageDialog(this, "Please write positive numbers!");
                                        return;
                                }

                                if (day.equalsIgnoreCase("Monday")) {
                                        pushUpsPerWeek[0] += pushUps;
                                } else if (day.equalsIgnoreCase("Tuesday")) {
                                        pushUpsPerWeek[1] += pushUps;
                                } else if (day.equalsIgnoreCase("Wednesday")) {
                                        pushUpsPerWeek[2] += pushUps;
                                } else if (day.equalsIgnoreCase("Thursday")) {
                                        pushUpsPerWeek[3] += pushUps;
                                } else if (day.equalsIgnoreCase("Friday")) {
                                        pushUpsPerWeek[4] += pushUps;
                                } else if (day.equalsIgnoreCase("Saturday")) {
                                        pushUpsPerWeek[5] += pushUps;
                                } else if (day.equalsIgnoreCase("Sunday")) {
                                        pushUpsPerWeek[6] += pushUps;
                                }

                                JOptionPane.showMessageDialog(this, "Great!!! You added: " + pushUps + " Push-Ups");

                        } catch (NumberFormatException e) {
                                JOptionPane.showMessageDialog(this, "Please write Push-Ups amount!");
                        }
                });

                JButton exitButton = new JButton("Back>");
                exitButton.setFont(new Font("Arial", Font.BOLD, 12));
                exitButton.setBackground(Color.decode("#C19875"));
                exitButton.putClientProperty("JButton.buttonType", "roundRect");
                exitButton.setPreferredSize(new Dimension(60, 60));
                exitButton.setMargin(new Insets(0, 0, 0, 0));  ///   Holds the text "Back>" strong in the center
                exitButton.addActionListener(event -> {
                        cardLayout.show(container, "Push-Ups");
                });
                panelForExit.add(exitButton);
                confirmButtonPanel.add(confirmButton);

                panelForTitle.add(panelForExit, BorderLayout.WEST);
                panelForTitle.add(tittleAddPushUps, BorderLayout.NORTH);

                panelForJCombo.add(days);

                add(panelForTitle, BorderLayout.NORTH);
                add(panelForJCombo, BorderLayout.CENTER);
                add(confirmButtonPanel, BorderLayout.SOUTH);

                setVisible(true);
        }
}
