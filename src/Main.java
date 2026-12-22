import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import com.formdev.flatlaf.FlatLightLaf;

public class Main {
    public static void main(String[] args) {

        JFrame window = new JFrame("Menu");
        window.setSize(1000, 800);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        FlatLightLaf.setup();

///              CardLayout
        CardLayout cardLayout = new CardLayout();
        JPanel container = new JPanel(cardLayout);

        JLabel showAveragePushUps = new JLabel();

        JLabel showAveragePullUps = new JLabel();

        JLabel showAverageSteps = new JLabel();

        JLabel showAverageCalories = new JLabel();

        JPanel averagePanel = new JPanel();
        averagePanel.setLayout(new GridLayout(4,1,0,0));

///           Push-Ups Panel



///           PullUpsPanel
        PullUpsPanel pullUpsPanel = new PullUpsPanel(cardLayout,container);

        container.add(pullUpsPanel, "Pull-Ups");

        AddPushUps addPushUps = new AddPushUps(cardLayout,container);
        container.add(addPushUps, "Add Push-Ups");

///           CaloriesPanel
        CaloriesPanel caloriesPanel = new CaloriesPanel(cardLayout, container);
        container.add(caloriesPanel, "Calories");

        RunningPanel runningPanel = new RunningPanel(cardLayout, container);
        container.add(runningPanel, "Running");

        RemovePushUps removePushUps = new RemovePushUps(cardLayout, container, addPushUps.pushUpsPerWeek);
        container.add(removePushUps, "Remove Push-Ups");

        ShowPushUpsInformation showPushUpsInformation = new ShowPushUpsInformation(cardLayout, container, addPushUps.pushUpsPerWeek);
        container.add(showPushUpsInformation, "Show Push-Ups Information");

        AddPullUps addPullUps = new AddPullUps(cardLayout, container);
        container.add(addPullUps, "Add Pull-Ups");

        RemovePullUps removePullUps = new RemovePullUps(cardLayout, container, addPullUps.pullUpsPerWeek);
        container.add(removePullUps, "Remove Pull-Ups");

        ShowPullUpsInformation showPullUpsInformation = new ShowPullUpsInformation(cardLayout, container, addPullUps.pullUpsPerWeek);
        container.add(showPullUpsInformation,"Show Pull-Ups Information");

        AddCalories addCalories = new AddCalories(cardLayout, container);
        container.add(addCalories, "Add calories");

        RemoveCalories removeCalories = new RemoveCalories(cardLayout, container, addCalories.caloriesPerWeek );
        container.add(removeCalories, "Remove calories");

        ShowCaloriesInfo showCaloriesInfo = new ShowCaloriesInfo(cardLayout, container, addCalories.caloriesPerWeek);
        container.add(showCaloriesInfo, "Show calories information");

        AverageCalories averageCalories = new AverageCalories(cardLayout,container);
        container.add(averageCalories, "Average calories");

        AddSteps addSteps = new AddSteps(cardLayout, container);
        container.add(addSteps, "Add steps");

        RemoveSteps removeSteps = new RemoveSteps(cardLayout, container, addSteps.stepsPerWeek);
        container.add(removeSteps,"Remove steps");

        ShowSteps showSteps = new ShowSteps(cardLayout, container, addSteps.stepsPerWeek);
        container.add(showSteps,"Show steps");

        PushUpsPanel pushUpsPanel = new PushUpsPanel(cardLayout,container);
        container.add(pushUpsPanel, "Push-Ups");
///            Panel for Buttons
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(1, 4, 45, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(90, 30, 0, 30)); //A little change by Buttons.


///             Panel for Tabel
        JPanel secondPanel = new JPanel();
        secondPanel.setLayout(new GridLayout(2, 1));
        secondPanel.setLayout(new BorderLayout(20,20));
//----------------------------------------------------------------------------------




        showAveragePushUps.setText("Average Push-Ups: ");
        showAveragePushUps.setFont(new Font("Arial", Font.BOLD, 28));
        showAveragePushUps.setHorizontalAlignment(SwingConstants.CENTER);

        showAveragePullUps.setText("Average Pull-Ups: ");
        showAveragePullUps.setFont(new Font("Arial", Font.BOLD, 28));
        showAveragePullUps.setHorizontalAlignment(SwingConstants.CENTER);

        showAverageSteps.setText("Average Steps: ");
        showAverageSteps.setFont(new Font("Arial", Font.BOLD, 28));
        showAverageSteps.setHorizontalAlignment(SwingConstants.CENTER);

        showAverageCalories.setText("Average Calories: ");
        showAverageCalories.setFont(new Font("Arial", Font.BOLD, 28));
        showAverageCalories.setHorizontalAlignment(SwingConstants.CENTER);






////            String [] dataUps_CalloriesArr  That is just an array for JTable.
        String[] dataUps_CalloriesArr = {
                "Day:",
                "Push-Ups",
                "Pull-Ups",
                "Running",
                "Calories"
        };


        Object[][] data = {
                {"         MONDAY", addPushUps.pushUpsPerWeek[0], addPullUps.pullUpsPerWeek[0], addSteps.stepsPerWeek[0], addCalories.caloriesPerWeek[0]},
                {"         TUESDAY", addPushUps.pushUpsPerWeek[1], addPullUps.pullUpsPerWeek[1], addSteps.stepsPerWeek[1], addCalories.caloriesPerWeek[1]},
                {"         WEDNESDAY", addPushUps.pushUpsPerWeek[2], addPullUps.pullUpsPerWeek[2], addSteps.stepsPerWeek[2], addCalories.caloriesPerWeek[2]},
                {"         THURSDAY", addPushUps.pushUpsPerWeek[3], addPullUps.pullUpsPerWeek[3], addSteps.stepsPerWeek[3], addCalories.caloriesPerWeek[3]},
                {"         FRIDAY", addPushUps.pushUpsPerWeek[4], addPullUps.pullUpsPerWeek[4], addSteps.stepsPerWeek[4], addCalories.caloriesPerWeek[4]},
                {"         SATURDAY", addPushUps.pushUpsPerWeek[5], addPullUps.pullUpsPerWeek[5], addSteps.stepsPerWeek[5], addCalories.caloriesPerWeek[5]},
                {"         SUNDAY", addPushUps.pushUpsPerWeek[6], addPullUps.pullUpsPerWeek[6], addSteps.stepsPerWeek[6], addCalories.caloriesPerWeek[6]}
        }; //// That is also an array for JTable.
        ///And of cource i have added days for beauty

////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

///             Buttons and ActionListener
        JButton pushupsButton = new JButton("PUSH-UPS");
        pushupsButton.setBackground(Color.decode("#E15A09"));
        pushupsButton.setFont(new Font("Arial", Font.BOLD,18));
        pushupsButton.setFocusPainted(false);
        pushupsButton.setBorderPainted(false);
        pushupsButton.putClientProperty("JButton.buttonType", "roundRect");
        pushupsButton.addActionListener(event -> {
            cardLayout.show(container, "Push-Ups");
        });

        JButton pullupsButton = new JButton("PULL-UPS");
        pullupsButton.setBackground(Color.decode("#E15A09"));
        pullupsButton.setFont(new Font("Arial", Font.BOLD,18));
        pullupsButton.setFocusPainted(false);
        pullupsButton.setBorderPainted(false);
        pullupsButton.putClientProperty("JButton.buttonType", "roundRect");
        pullupsButton.addActionListener(event -> {
            cardLayout.show(container, "Pull-Ups");
        });

        JButton calloriesButton = new JButton("CALORIES");
        calloriesButton.setBackground(Color.decode("#E15A09"));
        calloriesButton.setFont(new Font("Arial", Font.BOLD,18));
        calloriesButton.setFocusPainted(false);
        calloriesButton.setBorderPainted(false);
        calloriesButton.putClientProperty("JButton.buttonType", "roundRect");
        calloriesButton.addActionListener(event -> {
            cardLayout.show(container, "Calories");
        });

        JButton runningButton = new JButton("STEPS");
        runningButton.setBackground(Color.decode("#E15A09"));
        runningButton.setFont(new Font("Arial", Font.BOLD,18));
        runningButton.setFocusPainted(false);
        runningButton.setBorderPainted(false);
        runningButton.putClientProperty("JButton.buttonType", "roundRect");
        runningButton.addActionListener(event -> {
            cardLayout.show(container, "Running");
        });
//
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

///                 Tracker Table
        JTable trakerTabel = new JTable(data, dataUps_CalloriesArr) { ///Create an Table and adding arrays.

            /// @Override for bannig
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }   ///That is an another thing to cannot change anything in Table
        };

///             And creating an Empty Border.
        JScrollPane scrollPane = new JScrollPane(trakerTabel);
        scrollPane.setPreferredSize(new Dimension(0,200));
        scrollPane.setBorder(BorderFactory.createEmptyBorder( 0, 50, 20, 50));



        averagePanel.add(showAveragePushUps);
        averagePanel.add(showAveragePullUps);
        averagePanel.add(showAverageSteps);
        averagePanel.add(showAverageCalories);
        averagePanel.setBorder(BorderFactory.createEmptyBorder(35,20,35,20));

///          BorderLayout and adding every buttons variable
        panel.add(pushupsButton);
        panel.add(pullupsButton);
        panel.add(calloriesButton);
        panel.add(runningButton);
//


        secondPanel.add(scrollPane, BorderLayout.SOUTH);


//--------------------------------------------------------------------------------------

///          Panel for adding button´s panel and table´s panel
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(panel, BorderLayout.NORTH);
        mainPanel.add(averagePanel, BorderLayout.CENTER);
        mainPanel.add(secondPanel, BorderLayout.SOUTH);
        mainPanel.addComponentListener(new ComponentAdapter() {


                @Override
                public void componentShown(ComponentEvent event){
                    int averagePushUps = 0;
                    for (int i = 0; i<addPushUps.pushUpsPerWeek.length; i++){

                        averagePushUps += addPushUps.pushUpsPerWeek[i];
                    }
                    averagePushUps/=7;
                    showAveragePushUps.setText("Average Push-Ups: " + averagePushUps);
                }
            });


                mainPanel.addComponentListener(new ComponentAdapter() {

                @Override
                public void componentShown(ComponentEvent event){
                    int averagePullUps = 0;
                    for (int i = 0; i<addPullUps.pullUpsPerWeek.length; i++){

                        averagePullUps +=  addPullUps.pullUpsPerWeek[i];
                    }
                    averagePullUps/=7;
                    showAveragePullUps.setText("Average Pull-Ups: " + averagePullUps);
                }
            });

                mainPanel.addComponentListener(new ComponentAdapter() {


                @Override
                public void componentShown(ComponentEvent event){
                    int averageSteps = 0;
                    for (int i = 0; i<addSteps.stepsPerWeek.length; i++){

                        averageSteps += addSteps.stepsPerWeek[i];
                    }
                    averageSteps/=7;
                    showAverageSteps.setText("Average Steps: " + averageSteps);
                }
            });


                mainPanel.addComponentListener(new ComponentAdapter() {

                @Override
                public void componentShown(ComponentEvent event){
                    int averageCalories = 0;
                    for (int i = 0; i<addCalories.caloriesPerWeek.length; i++){

                        averageCalories +=  addCalories.caloriesPerWeek[i];
                    }
                    averageCalories/=7;
                    showAverageCalories.setText("Average Calories: "+ averageCalories);
                }
            });

        mainPanel.addComponentListener(new ComponentAdapter() {

            @Override
            public void componentShown(ComponentEvent event){
                for (int i = 0; i<7; i++){

                    trakerTabel.setValueAt(addPushUps.pushUpsPerWeek[i], i,1);

                    trakerTabel.setValueAt(addPullUps.pullUpsPerWeek[i], i,2);

                    trakerTabel.setValueAt(addSteps.stepsPerWeek[i], i,3);

                    trakerTabel.setValueAt(addCalories.caloriesPerWeek[i], i,4);
                }
            }
        });
//--------------------------------------------------------------------------------------
///           Adding mainPanel in container
        container.add(mainPanel, "Main");
//--------------------------------------------------------------------------------------

///           Finally, adding container in JFrame "window". And show container by "cardLayout"
        window.add(container);
        cardLayout.show(container, "Main");

//////////////////////////////////////////////////////////////////////////////////////////////////////////////

        window.setVisible(true);
    }
}