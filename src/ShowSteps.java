import com.formdev.flatlaf.ui.FlatUIUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;

public class ShowSteps extends JPanel {

    public ShowSteps(CardLayout cardLayout, JPanel container, int[] addStepsPerWeek) {

        setLayout(new BorderLayout());

        JPanel tittlePanel = new JPanel();
        tittlePanel.setLayout(new BorderLayout());
        tittlePanel.setBorder(BorderFactory.createEmptyBorder(50,0,0,0));

        JPanel exitButtonPanel = new JPanel();
        exitButtonPanel.setLayout(new GridLayout(1, 1));
        exitButtonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel tablePanel = new JPanel();
        tablePanel.setLayout(new BorderLayout());
        tablePanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 0, 100));

        JLabel tittle = new JLabel("SHOW Steps INFORMATION");
        tittle.setHorizontalAlignment(SwingConstants.CENTER);
        tittle.setFont(new Font("Arial", Font.BOLD, 55));

        JButton exitButton = new JButton("Back>");
        exitButton.setBackground(Color.decode("#C19875"));
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.putClientProperty("JButton.buttonType", "roundRect");
        exitButton.setPreferredSize(new Dimension(60, 60));
        exitButton.setMargin(new Insets(0, 0, 0, 0));
        exitButton.addActionListener(event -> {
            cardLayout.show(container, "Running");
        });

        String[] data = {
                "Days:",
                "Steps"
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
            public void componentShown(ComponentEvent event) {
                for (int i = 0; i < addStepsPerWeek.length; i++) {
                    table.setValueAt(addStepsPerWeek[i], i, 1);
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
        tittlePanel.add(tittle, BorderLayout.NORTH);

        add(tittlePanel, BorderLayout.NORTH);
        add(tablePanel, BorderLayout.CENTER);

        setVisible(true);
    }
}
