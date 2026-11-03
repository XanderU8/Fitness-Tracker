import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicButtonUI;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicSpinnerUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.Map;

/** Shared Swing styles and layouts; no external dependency required. */
public final class UiTheme {
    public static final Color BACKGROUND = new Color(244, 246, 245);
    public static final Color TEXT = new Color(29, 45, 37);
    public static final Color MUTED = new Color(101, 118, 108);
    public static final Color GREEN = new Color(35, 113, 75);
    public static final Color SIDEBAR = new Color(24, 43, 33);
    public static final Color SIDEBAR_TEXT = new Color(183, 202, 190);
    private static final String[] DAYS = {"Choose a day", "Monday", "Tuesday", "Wednesday",
            "Thursday", "Friday", "Saturday", "Sunday"};

    private UiTheme() {}

    public static void install() {
        try {
            for (UIManager.LookAndFeelInfo look : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(look.getName())) {
                    UIManager.setLookAndFeel(look.getClassName());
                    break;
                }
            }
        } catch (Exception exception) {
            // Shared styles also work with the platform default look and feel.
        }
        UIManager.put("defaultFont", new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        UIManager.put("control", BACKGROUND);
        UIManager.put("text", TEXT);
        UIManager.put("nimbusBase", GREEN);
        UIManager.put("nimbusFocus", new Color(131, 182, 151));
        UIManager.put("nimbusSelectionBackground", GREEN);
        UIManager.put("ComboBox.background", Color.WHITE);
        UIManager.put("Table.background", Color.WHITE);
    }

    public static JLabel label(String text, int size, int style, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font(Font.SANS_SERIF, style, size));
        label.setForeground(color);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        return label;
    }

    public static JPanel stack() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    public static JPanel page(String title, String subtitle) {
        JPanel page = new JPanel(new BorderLayout(0, 28));
        page.setBackground(BACKGROUND);
        page.setBorder(new EmptyBorder(36, 32, 28, 32));
        JPanel heading = stack();
        heading.add(label("FITNESS TRACKER  /  YOUR WEEK", 10, Font.BOLD, GREEN));
        heading.add(Box.createVerticalStrut(12));
        heading.add(label(title, 30, Font.BOLD, TEXT));
        heading.add(Box.createVerticalStrut(8));
        heading.add(label(subtitle, 13, Font.PLAIN, MUTED));
        page.add(heading, BorderLayout.NORTH);
        return page;
    }

    public static JPanel card() {
        JPanel panel = new JPanel(new BorderLayout(0, 16)) {
            @Override
            protected void paintComponent(Graphics graphics) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(Color.WHITE);
                g.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g.setColor(new Color(226, 232, 228));
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
                g.dispose();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(new EmptyBorder(22, 22, 22, 22));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    public static JButton button(String text, boolean primary) {
        JButton button = new JButton(text);
        button.setUI(new BasicButtonUI() {
            @Override
            public void paint(Graphics graphics, JComponent component) {
                AbstractButton control = (AbstractButton) component;
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color fill = control.getBackground();
                if (control.isEnabled() && control.getModel().isPressed()) fill = fill.darker();
                else if (control.isEnabled() && control.getModel().isRollover()) fill = fill.darker();
                g.setColor(fill);
                g.fillRoundRect(0, 0, control.getWidth(), control.getHeight(), 12, 12);
                if (control.hasFocus()) {
                    g.setColor(new Color(122, 174, 144));
                    g.setStroke(new BasicStroke(2));
                    g.drawRoundRect(2, 2, control.getWidth() - 5, control.getHeight() - 5, 10, 10);
                }
                g.dispose();
                super.paint(graphics, component);
            }
        });
        button.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 13));
        button.setBackground(primary ? GREEN : new Color(233, 240, 236));
        button.setForeground(primary ? Color.WHITE : GREEN);
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setRolloverEnabled(true);
        button.setBorder(new EmptyBorder(13, 16, 13, 16));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        return button;
    }

    public static void selectNavigation(Map<String, JButton> buttons, String selected) {
        buttons.forEach((route, button) -> {
            boolean active = route.equals(selected);
            button.setBackground(active ? new Color(54, 82, 63) : SIDEBAR);
            button.setForeground(active ? Color.WHITE : SIDEBAR_TEXT);
            button.getAccessibleContext().setAccessibleDescription(active ? "Current section" : "Open " + button.getText());
            button.repaint();
        });
    }

    public static JButton link(String text, CardLayout layout, JPanel container, String route, boolean primary) {
        JButton button = button(text, primary);
        button.addActionListener(event -> layout.show(container, route));
        return button;
    }

    public static JPanel category(CardLayout layout, JPanel container, String title, String subtitle,
                                  String addRoute, String removeRoute, String historyRoute, String averageRoute) {
        JPanel page = page(title, subtitle);
        JPanel content = stack();
        JPanel actions = card();
        JPanel heading = stack();
        heading.add(label("Keep your week moving.", 21, Font.BOLD, TEXT));
        heading.add(Box.createVerticalStrut(8));
        heading.add(label("Choose an action to manage your activity.", 13, Font.PLAIN, MUTED));
        actions.add(heading, BorderLayout.NORTH);
        JPanel buttons = new JPanel(new GridLayout(0, 1, 0, 12));
        buttons.setOpaque(false);
        buttons.add(link("+  Add entry", layout, container, addRoute, true));
        buttons.add(link("Remove entry", layout, container, removeRoute, false));
        buttons.add(link("View weekly history", layout, container, historyRoute, false));
        if (averageRoute != null) {
            buttons.add(link("View daily average", layout, container, averageRoute, false));
        } else {
            buttons.add(label("Daily averages are coming soon.", 12, Font.PLAIN, MUTED));
        }
        actions.add(buttons, BorderLayout.CENTER);
        actions.setMaximumSize(new Dimension(560, actions.getPreferredSize().height));
        content.add(actions);
        content.add(Box.createVerticalStrut(20));
        content.add(link("Back to overview", layout, container, "Main", false));
        content.add(Box.createVerticalGlue());
        page.add(content, BorderLayout.CENTER);
        return page;
    }

    public static JPanel entryForm(CardLayout layout, JPanel container, String metric,
                                    String backRoute, boolean remove) {
        String action = remove ? "Remove" : "Add";
        JPanel page = page(action + " " + metric, "Small steps. Consistent progress.");
        JPanel content = stack();
        JPanel form = card();
        JPanel fields = stack();
        fields.add(label("Entry details", 20, Font.BOLD, TEXT));
        fields.add(Box.createVerticalStrut(10));
        fields.add(label("Preview only — entries aren't saved yet.", 12, Font.PLAIN, MUTED));
        fields.add(Box.createVerticalStrut(28));
        JComboBox<String> days = new JComboBox<>(DAYS);
        days.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() { return arrowButton(false); }
        });
        days.setBackground(Color.WHITE);
        days.setForeground(TEXT);
        days.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        days.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 211, 202)), new EmptyBorder(4, 8, 4, 4)));
        days.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        days.setPreferredSize(new Dimension(300, 44));
        days.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel dayLabel = label("Day of the week", 13, Font.BOLD, TEXT);
        dayLabel.setLabelFor(days);
        fields.add(dayLabel);
        fields.add(Box.createVerticalStrut(8));
        fields.add(days);
        fields.add(Box.createVerticalStrut(22));
        JSpinner amount = new JSpinner(new SpinnerNumberModel(1, 1, Integer.MAX_VALUE, 1));
        amount.setUI(new BasicSpinnerUI() {
            @Override
            protected Component createNextButton() {
                JButton button = arrowButton(true);
                installNextButtonListeners(button);
                return button;
            }

            @Override
            protected Component createPreviousButton() {
                JButton button = arrowButton(false);
                installPreviousButtonListeners(button);
                return button;
            }
        });
        amount.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(198, 211, 202)), new EmptyBorder(4, 8, 4, 4)));
        JFormattedTextField amountText = ((JSpinner.DefaultEditor) amount.getEditor()).getTextField();
        amountText.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 14));
        amountText.setForeground(TEXT);
        amountText.setBackground(Color.WHITE);
        amountText.setBorder(new EmptyBorder(0, 0, 0, 8));
        ((JSpinner.DefaultEditor) amount.getEditor()).setOpaque(false);
        amountText.setHorizontalAlignment(SwingConstants.LEFT);
        amount.setBackground(Color.WHITE);
        amount.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
        amount.setPreferredSize(new Dimension(300, 44));
        amount.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel amountLabel = label("Amount (" + metric + ")", 13, Font.BOLD, TEXT);
        amountLabel.setLabelFor(amount);
        fields.add(amountLabel);
        fields.add(Box.createVerticalStrut(8));
        fields.add(amount);
        fields.add(Box.createVerticalStrut(26));
        JButton confirm = button("Preview " + action.toLowerCase() + " entry", true);
        JLabel status = label("Choose a day and enter an amount.", 12, Font.PLAIN, MUTED);
        confirm.addActionListener(event -> {
            if (days.getSelectedIndex() == 0) {
                status.setText("Please choose a day first.");
                days.requestFocusInWindow();
                return;
            }
            try {
                amount.commitEdit();
                status.setText(action + " " + amount.getValue() + " " + metric + " / " + days.getSelectedItem() + " (preview)");
            } catch (java.text.ParseException exception) {
                status.setText("Enter a whole number greater than zero.");
                amount.requestFocusInWindow();
            }
        });
        fields.add(confirm);
        form.add(fields, BorderLayout.CENTER);
        form.add(status, BorderLayout.SOUTH);
        form.setMaximumSize(new Dimension(560, form.getPreferredSize().height));
        content.add(form);
        content.add(Box.createVerticalStrut(20));
        content.add(link("Back to " + sectionName(backRoute), layout, container, backRoute, false));
        content.add(Box.createVerticalGlue());
        page.add(content, BorderLayout.CENTER);
        return page;
    }

    private static String sectionName(String route) {
        return route.equals("Running") ? "steps" : route.toLowerCase(java.util.Locale.ROOT);
    }

    private static JButton arrowButton(boolean up) {
        JButton button = new JButton(new Icon() {
            public int getIconWidth() { return 12; }
            public int getIconHeight() { return 8; }
            public void paintIcon(Component component, Graphics graphics, int x, int y) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(GREEN);
                g.setStroke(new BasicStroke(1.6f));
                int top = up ? y + 6 : y + 2;
                int bottom = up ? y + 2 : y + 6;
                g.drawLine(x + 2, top, x + 6, bottom);
                g.drawLine(x + 6, bottom, x + 10, top);
                g.dispose();
            }
        });
        button.setUI(new BasicButtonUI());
        button.setBorder(new EmptyBorder(2, 6, 2, 6));
        button.setBackground(Color.WHITE);
        button.setFocusable(false);
        button.getAccessibleContext().setAccessibleName(up ? "Increase amount" : "Expand or decrease");
        return button;
    }

    public static JScrollPane table(Object[][] rows, String[] columns) {
        JTable table = new JTable(rows, columns) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        table.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
        table.setForeground(TEXT);
        table.setRowHeight(38);
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setSelectionBackground(new Color(220, 237, 226));
        table.setSelectionForeground(TEXT);
        table.setFillsViewportHeight(true);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 36));
        DefaultTableCellRenderer cells = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable owner, Object value, boolean selected,
                                                           boolean focused, int row, int column) {
                super.getTableCellRendererComponent(owner, value, selected, focused, row, column);
                setBorder(new EmptyBorder(0, 12, 0, 12));
                setHorizontalAlignment(column == 0 ? LEFT : RIGHT);
                if (!selected) setBackground(row % 2 == 0 ? Color.WHITE : new Color(248, 250, 249));
                return this;
            }
        };
        table.setDefaultRenderer(Object.class, cells);
        DefaultTableCellRenderer headers = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable owner, Object value, boolean selected,
                                                           boolean focused, int row, int column) {
                super.getTableCellRendererComponent(owner, value, selected, focused, row, column);
                setHorizontalAlignment(column == 0 ? LEFT : RIGHT);
                return this;
            }
        };
        headers.setBackground(new Color(238, 243, 240));
        headers.setForeground(MUTED);
        headers.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 11));
        headers.setBorder(new EmptyBorder(10, 12, 10, 12));
        table.getTableHeader().setDefaultRenderer(headers);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setColumnHeaderView(table.getTableHeader());
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));
        scroll.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            @Override
            protected JButton createDecreaseButton(int orientation) { return emptyButton(); }
            @Override
            protected JButton createIncreaseButton(int orientation) { return emptyButton(); }
            private JButton emptyButton() {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(0, 0));
                return button;
            }
            @Override
            protected void paintTrack(Graphics g, JComponent c, Rectangle bounds) {
                g.setColor(Color.WHITE);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }
            @Override
            protected void paintThumb(Graphics graphics, JComponent c, Rectangle bounds) {
                Graphics2D g = (Graphics2D) graphics.create();
                g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g.setColor(new Color(193, 208, 199));
                g.fillRoundRect(bounds.x + 2, bounds.y, bounds.width - 4, bounds.height, 6, 6);
                g.dispose();
            }
        });
        scroll.setPreferredSize(new Dimension(500, 330));
        return scroll;
    }

    public static JPanel history(CardLayout layout, JPanel container, String title,
                                 String backRoute, Object[][] rows, String[] columns) {
        JPanel page = page(title, "A closer look at your weekly activity.");
        JPanel card = card();
        card.add(label("Weekly log  /  sample data", 16, Font.BOLD, TEXT), BorderLayout.NORTH);
        card.add(table(rows, columns), BorderLayout.CENTER);
        page.add(card, BorderLayout.CENTER);
        page.add(link("Back to " + sectionName(backRoute), layout, container, backRoute, false), BorderLayout.SOUTH);
        return page;
    }
}
