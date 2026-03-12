 import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class TrafficLane {
    String name;
    Queue<Integer> vehicles;

    TrafficLane(String name, int count) {
        this.name = name;
        vehicles = new LinkedList<>();
        for (int i = 0; i < count; i++) {
            vehicles.add(i);
        }
    }

    int getVehicleCount() {
        return vehicles.size();
    }
}

public class SmartTrafficSignalGUI extends JFrame implements ActionListener {

    JTextField northField, southField, eastField, westField;
    JTextArea resultArea;
    JButton calculateButton;

    SmartTrafficSignalGUI() {

        setTitle("Smart Adaptive Traffic Signal System");
        setSize(400,400);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("North Vehicles:"));
        northField = new JTextField(10);
        add(northField);

        add(new JLabel("South Vehicles:"));
        southField = new JTextField(10);
        add(southField);

        add(new JLabel("East Vehicles:"));
        eastField = new JTextField(10);
        add(eastField);

        add(new JLabel("West Vehicles:"));
        westField = new JTextField(10);
        add(westField);

        calculateButton = new JButton("Calculate Signal");
        add(calculateButton);

        resultArea = new JTextArea(10,30);
        add(new JScrollPane(resultArea));

        calculateButton.addActionListener(this);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        int north = Integer.parseInt(northField.getText());
        int south = Integer.parseInt(southField.getText());
        int east = Integer.parseInt(eastField.getText());
        int west = Integer.parseInt(westField.getText());

        java.util.List<TrafficLane> lanes = new ArrayList<>();
        lanes.add(new TrafficLane("North", north));
        lanes.add(new TrafficLane("South", south));
        lanes.add(new TrafficLane("East", east));
        lanes.add(new TrafficLane("West", west));

        lanes.sort((a,b) -> b.getVehicleCount() - a.getVehicleCount());

        TrafficLane highest = lanes.get(0);
        int greenTime = highest.getVehicleCount() * 2;

        resultArea.setText("");
        resultArea.append("Green Signal: " + highest.name + "\n");
        resultArea.append("Vehicles: " + highest.getVehicleCount() + "\n");
        resultArea.append("Green Time: " + greenTime + " seconds\n");
    }

    public static void main(String[] args) {
        new SmartTrafficSignalGUI();
    }
}
