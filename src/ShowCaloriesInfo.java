import com.formdev.flatlaf.ui.FlatUIUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class ShowCaloriesInfo extends JPanel {

    public ShowCaloriesInfo(CardLayout cardLayout, JPanel container, int[] addCaloriesPerWeek) {

        setLayout(new BorderLayout());

        JPanel tittlePanel = new JPanel(new BorderLayout());
        tittlePanel.setBorder(BorderFactory.createEmptyBorder(50, 0, 0, 0));

        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 200, 100));

        JPanel exitButtonPanel = new JPanel();
        exitButtonPanel.setLayout(new GridLayout(1, 1));
        exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(0, 25, 0, 0));

        JLabel addCaloriesTittle = new JLabel("SHOW Calories information");
        addCaloriesTittle.setHorizontalAlignment(SwingConstants.CENTER);
        addCaloriesTittle.setFont(new Font("Arial", Font.BOLD, 50));

        JButton exitButton = new JButton("Back>");
        exitButton.setBackground(Color.decode("#C19875"));
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.putClientProperty("JButton.buttonType", "roundRect");
        exitButton.setPreferredSize(new Dimension(60, 60));
        exitButton.setMargin(new Insets(0, 0, 0, 0));
        exitButton.addActionListener(event -> {
            cardLayout.show(container, "Calories");
        });

        String[] data = {
                "Days: ",
                "Calories"
        };

        Object[][] objects = {
                {"Monday", 2500},
                {"Tuesday", 1200},
                {"Wednesday", 1560},
                {"Thursday", 9200},
                {"Friday", 2530},
                {"Saturday", 5400},
                {"Sunday", 3502}
        };

        JTable table = new JTable(objects, data) {

            @Override

            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table.setBackground(Color.decode("#F6BE8C"));
        table.getTableHeader().setBackground(Color.decode("#C19875"));
        table.setFont(new Font("Arial", Font.BOLD, 15));
        table.setFillsViewportHeight(true);

        addComponentListener(new ComponentAdapter() {

            @Override
            public void componentShown(ComponentEvent evnet) {

                for (int i = 0; i < addCaloriesPerWeek.length; i++) {
                    table.setValueAt(addCaloriesPerWeek[i], i, 1);
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table) {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                if (getColumnHeader() == null) {
                    return;
                }

                Graphics2D g2 = (Graphics2D) g.create();

                g2.clipRect(0, 0, getWidth(),
                        getColumnHeader().getY() + getColumnHeader().getHeight());

                g2.setColor(table.getTableHeader().getBackground());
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
        table.setPreferredScrollableViewportSize(table.getPreferredSize());
        tablePanel.add(scrollPane, BorderLayout.NORTH);

        exitButtonPanel.add(exitButton);

        tittlePanel.add(exitButtonPanel, BorderLayout.WEST);
        tittlePanel.add(addCaloriesTittle, BorderLayout.NORTH);

        add(tittlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        setVisible(true);
    }
}
