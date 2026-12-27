/// I´m sorry, i did a lot of mistakes, but now i´d fix it.

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.table.DefaultTableModel.*; ///using a new import class! "DefaultTabelModel"


public class PushUpsPanel extends JPanel {


        public PushUpsPanel(CardLayout cardLayout, JPanel container) {

                setLayout(new BorderLayout());

                JPanel panelForPushUpsTitle = new JPanel(new BorderLayout());
                panelForPushUpsTitle.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

                JPanel exitButtonPanel = new JPanel();
                exitButtonPanel.setLayout(new GridLayout(1, 1));
                exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(0,25,0,0));

                JLabel pushUpsLabelTitle = new JLabel("PUSH-Ups MENU");
                pushUpsLabelTitle.setFont(new Font("Arial", Font.BOLD, 30));
                pushUpsLabelTitle.setHorizontalAlignment(SwingConstants.CENTER);

                JButton addPushUpsButton = new JButton("Add Push-Ups");
                addPushUpsButton.setFont(new Font("Arial", Font.BOLD, 38));
                addPushUpsButton.setBackground(Color.decode("#E15A09"));
                addPushUpsButton.putClientProperty("JButton.buttonType", "roundRect");
                addPushUpsButton.addActionListener(event -> {
                        cardLayout.show(container, "Add Push-Ups");
                });

                JButton removePushUpsButton = new JButton("Remove Push-Ups");
                removePushUpsButton.setBackground(Color.decode("#E15A09"));
                removePushUpsButton.putClientProperty("JButton.buttonType", "roundRect");
                removePushUpsButton.setFont(new Font("Arial", Font.BOLD, 38));
                removePushUpsButton.addActionListener(event -> {
                        cardLayout.show(container, "Remove Push-Ups");
                });

                JButton showPushUpsInfo = new JButton("Show Push-Ups Information");
                showPushUpsInfo.setFont(new Font("Arial", Font.BOLD, 38));
                showPushUpsInfo.setBackground(Color.decode("#E15A09"));
                showPushUpsInfo.putClientProperty("JButton.buttonType", "roundRect");
                showPushUpsInfo.addActionListener(event -> {
                        cardLayout.show(container, "Show Push-Ups Information");
                });

                JButton exitButton = new JButton("Back>");
                exitButton.setFont(new Font("Arial", Font.BOLD, 12));
                exitButton.setPreferredSize(new Dimension(60, 60));
                exitButton.putClientProperty("JButton.buttonType", "roundRect");
                exitButton.setBackground(Color.decode("#C19875"));
                exitButton.setMargin(new Insets(0, 0, 0, 0));  /// Holds the text "Back>" strong in the center
                exitButton.addActionListener(event -> {
                        cardLayout.show(container, "Main");
                });

                exitButtonPanel.add(exitButton);

                panelForPushUpsTitle.add(exitButtonPanel, BorderLayout.WEST);
                panelForPushUpsTitle.add(pushUpsLabelTitle, BorderLayout.NORTH);

                JPanel panelForButtons = new JPanel();
                panelForButtons.setLayout(new GridLayout(3, 1, 0, 50));
                panelForButtons.setBorder(BorderFactory.createEmptyBorder(90, 260, 90, 260));


                panelForButtons.add(addPushUpsButton);
                panelForButtons.add(removePushUpsButton);
                panelForButtons.add(showPushUpsInfo);

                add(panelForPushUpsTitle, BorderLayout.NORTH);
                add(panelForButtons, BorderLayout.CENTER);
        }
}



