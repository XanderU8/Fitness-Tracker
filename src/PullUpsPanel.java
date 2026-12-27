import javax.swing.*;
import java.awt.*;

public class PullUpsPanel extends JPanel{

///         Add public PullUps
        public PullUpsPanel(CardLayout cardLayout, JPanel container){
                setLayout(new BorderLayout());

        JPanel panelForTitle = new JPanel(new BorderLayout());
        panelForTitle.setBorder(BorderFactory.createEmptyBorder(50,0,0,0));

        JPanel panelForExitButton = new JPanel();
        panelForExitButton.setBorder(BorderFactory.createEmptyBorder(0,25,0,0));
        panelForExitButton.setLayout(new GridLayout(1,1));

        JLabel pullUpsTitle = new JLabel("PULL-Ups MENU");
        pullUpsTitle.setFont(new Font("Arial", Font.BOLD, 30));
        pullUpsTitle.setHorizontalAlignment(SwingConstants.CENTER);
        panelForTitle.add(pullUpsTitle);


        JButton addPullUpsButton = new JButton("Add Pull-Ups");
        addPullUpsButton.setFont(new Font("Arial", Font.BOLD,38));
        addPullUpsButton.setBackground(Color.decode("#E15A09"));
        addPullUpsButton.putClientProperty("JButton.buttonType", "roundRect");
        addPullUpsButton.addActionListener(event ->{
                cardLayout.show(container, "Add Pull-Ups");
        });


        JButton removePullUpsButton = new JButton("Remove Pull-Ups");
        removePullUpsButton.setFont(new Font("Arial", Font.BOLD,38));
        removePullUpsButton.setBackground(Color.decode("#E15A09"));
        removePullUpsButton.putClientProperty("JButton.buttonType", "roundRect");
        removePullUpsButton.addActionListener(event ->{
                cardLayout.show(container,"Remove Pull-Ups");
        });

        JButton showPullUpsInfo = new JButton("Show Pull-Ups Information");
        showPullUpsInfo.setFont(new Font("Arial", Font.BOLD,38));
        showPullUpsInfo.setBackground(Color.decode("#E15A09"));
        showPullUpsInfo.putClientProperty("JButton.buttonType", "roundRect");
        showPullUpsInfo.addActionListener(event ->{
                cardLayout.show(container, "Show Pull-Ups Information");
        });

        JButton backPullUpsButton = new JButton("Back>");
        backPullUpsButton.setFont(new Font("Arial", Font.BOLD, 12));
        backPullUpsButton.setPreferredSize(new Dimension(60, 60));
        backPullUpsButton.putClientProperty("JButton.buttonType", "roundRect");
        backPullUpsButton.setBackground(Color.decode("#C19875"));
        backPullUpsButton.setMargin(new Insets(0, 0, 0, 0));
        backPullUpsButton.addActionListener(event -> {
                cardLayout.show(container, "Main");
        });


        panelForExitButton.add(backPullUpsButton);

        panelForTitle.add(panelForExitButton, BorderLayout.WEST);
        panelForTitle.add(pullUpsTitle, BorderLayout.NORTH);

        JPanel panelForButtons = new JPanel();
        panelForButtons.setLayout(new GridLayout(3,1,0,50));
        panelForButtons.setBorder(BorderFactory.createEmptyBorder(90,260,90,260));




        panelForButtons.add(addPullUpsButton);
        panelForButtons.add(removePullUpsButton);
        panelForButtons.add(showPullUpsInfo);






        add(panelForTitle, BorderLayout.NORTH);
        add(panelForButtons, BorderLayout.CENTER);


        setVisible(true);
        }
}
