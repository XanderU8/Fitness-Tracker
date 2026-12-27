import com.formdev.flatlaf.ui.FlatUIUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class ShowPullUpsInformation extends JPanel {
    public ShowPullUpsInformation(CardLayout cardLayout, JPanel container, int[] pullUpsPerWeek) {

        setLayout(new BorderLayout());

        JPanel tittlePanel = new JPanel();
        tittlePanel.setLayout(new BorderLayout());
        tittlePanel.setBorder(BorderFactory.createEmptyBorder(50,0,0,0));

        JPanel exitButtonPanel = new JPanel();
        exitButtonPanel.setLayout(new GridLayout(1, 1));
        exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(0,25,0,0));

        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 100));

        JLabel showPullUpsText = new JLabel("SHOW Pull-Ups");
        showPullUpsText.setHorizontalAlignment(SwingConstants.CENTER);
        showPullUpsText.setFont(new Font("Arial", Font.BOLD, 50));

        JButton exitButton = new JButton("Back>");
        exitButton.setBackground(Color.decode("#C19875"));
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.putClientProperty("JButton.buttonType", "roundRect");
        exitButton.setPreferredSize(new Dimension(60, 60));
        exitButton.setMargin(new Insets(0, 0, 0, 0));
        exitButton.addActionListener(event -> {
            cardLayout.show(container, "Pull-Ups");
        });

        String[] data = {
                "Days:",
                "Pull-Ups"
        };

        Object[][] objects = {
                {"Monday", 0},
                {"Tuesday", 0},
                {"Wednesday", 0},
                {"Thursday", 0},
                {"Friday", 0},
                {"Saturday", 0},
                {"Sunday", 0}
        };

        JTable infoTable = new JTable(objects, data) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        infoTable.setBackground(Color.decode("#F6BE8C"));
        infoTable.getTableHeader().setBackground(Color.decode("#C19875"));
        infoTable.setFont(new Font("Arial", Font.BOLD,15));
        infoTable.setFillsViewportHeight(true);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent event) {

                for (int i = 0; i < pullUpsPerWeek.length; i++) {
                    infoTable.setValueAt(pullUpsPerWeek[i], i, 1);
                }
            }
        });


        JScrollPane scrollPane = new JScrollPane(infoTable) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (getColumnHeader() == null) {
                    return;
                }

                Graphics2D g2 = (Graphics2D) g.create();

                g2.clipRect(0, 0, getWidth(),
                        getColumnHeader().getY() + getColumnHeader().getHeight());

                g2.setColor(infoTable.getTableHeader().getBackground());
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
        infoTable.setPreferredScrollableViewportSize(infoTable.getPreferredSize());
        tablePanel.add(scrollPane, BorderLayout.NORTH);

        exitButtonPanel.add(exitButton);

        tittlePanel.add(exitButtonPanel, BorderLayout.WEST);
        tittlePanel.add(showPullUpsText, BorderLayout.NORTH);

        add(tittlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        setVisible(true);
    }
}

