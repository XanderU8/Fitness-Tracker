import com.formdev.flatlaf.ui.FlatUIUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class ShowPushUpsInformation extends JPanel {

    public ShowPushUpsInformation(CardLayout cardLayout, JPanel container, int[] pushUpsPerWeek) {

        setLayout(new BorderLayout());

        JPanel panelForTittle = new JPanel();
        panelForTittle.setLayout(new BorderLayout());
        panelForTittle.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JPanel panelForExitButton = new JPanel();
        panelForExitButton.setLayout(new GridLayout(1, 1));
        panelForExitButton.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JPanel panelForInfo = new JPanel();
        panelForInfo.setLayout(new BorderLayout());
        panelForInfo.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 100));

        JLabel pushUpsInfo = new JLabel("SHOW Push-Ups INFORMATION");
        pushUpsInfo.setFont(new Font("Arial", Font.BOLD, 45));
        pushUpsInfo.setHorizontalAlignment(SwingConstants.CENTER);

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

        panelForTittle.add(panelForExitButton, BorderLayout.WEST);
        panelForTittle.add(pushUpsInfo, BorderLayout.NORTH);



        String[] columns = {
                "Days",
                "Push-Ups"
        };

        Object[][] objects = {
                {"Monday", pushUpsPerWeek[0]},
                {"Tuesday", pushUpsPerWeek[1]},
                {"Wednesday", pushUpsPerWeek[2]},
                {"Thursday", pushUpsPerWeek[3]},
                {"Friday", pushUpsPerWeek[4]},
                {"Saturday", pushUpsPerWeek[5]},
                {"Sunday", pushUpsPerWeek[6]}
        };

        JTable trakerTabel = new JTable(objects, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        trakerTabel.setBackground(Color.decode("#F6BE8C"));
        trakerTabel.getTableHeader().setBackground(Color.decode("#C19875"));
        trakerTabel.setFont(new Font("Arial", Font.BOLD, 15));
        trakerTabel.setFillsViewportHeight(true);
        addComponentListener(new ComponentAdapter() {

            @Override
            /// Why do i need to have this method. It isn´t even used!!!
            public void componentShown(ComponentEvent event) {
                for (int i = 0; i < pushUpsPerWeek.length; i++) {
                    trakerTabel.setValueAt(pushUpsPerWeek[i], i, 1);/// Also "1" bedeutet, dass es eine Zeile von Tabel ist.
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(trakerTabel) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (getColumnHeader() == null) {
                    return;
                }

                Graphics2D g2 = (Graphics2D) g.create();

                g2.clipRect(0, 0, getWidth(),
                        getColumnHeader().getY() + getColumnHeader().getHeight());

                g2.setColor(trakerTabel.getTableHeader().getBackground());
                FlatUIUtils.setRenderingHints(g2);

                FlatUIUtils.paintComponentBackground(
                        g2, 0, 0, getWidth(), getHeight(),
                        FlatUIUtils.getBorderFocusWidth(this),
                        FlatUIUtils.getBorderArc(this)
                );
                g2.dispose();
            }
        };

        scrollPane.putClientProperty("FlatLaf.style", "arc: 20");
        trakerTabel.setPreferredScrollableViewportSize(trakerTabel.getPreferredSize());
        panelForInfo.add(scrollPane, BorderLayout.NORTH);

        add(panelForTittle, BorderLayout.NORTH);
        add(panelForInfo, BorderLayout.CENTER);
    }
}
