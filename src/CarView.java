import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Displays the car simulator and forwards user commands
 * to the Controller.
 *
 * Receives Model updates through CarModelListener.
 */
public class CarView extends JFrame implements CarModelListener {
    public static final int X = 800;
    public static final int Y = 800;

    CarController carC;

    private DrawPanel drawPanel = new DrawPanel(X, Y - 240);

    JPanel controlPanel = new JPanel();
    JPanel gasPanel = new JPanel();

    JSpinner gasSpinner;
    int gasAmount = 50;
    JLabel gasLabel = new JLabel("Amount of gas");

    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");
    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");

    JButton addCarButton = new JButton("Add car");
    JButton removeCarButton = new JButton("Remove car");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");

    public CarView(String framename, CarController cc) {
        this.carC = cc;
        initComponents(framename);
    }

    @Override
    public void modelChanged(ArrayList<Car> cars) {
        drawPanel.setCars(cars);
        drawPanel.repaint();
    }

    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X, Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(
                        gasAmount,
                        0,
                        100,
                        1
                );

        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
            gasAmount = (int) ((JSpinner) e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));

        controlPanel.add(gasButton);
        controlPanel.add(turboOnButton);
        controlPanel.add(brakeButton);
        controlPanel.add(turboOffButton);
        controlPanel.add(leftButton);
        controlPanel.add(rightButton);
        controlPanel.add(addCarButton);
        controlPanel.add(removeCarButton);

        controlPanel.setPreferredSize(
                new Dimension((X / 2) + 4, 200)
        );
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);

        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(
                new Dimension(X / 5 - 15, 200)
        );
        this.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(
                new Dimension(X / 5 - 15, 200)
        );
        this.add(stopButton);

        gasButton.addActionListener(e -> {
            carC.gas(gasAmount);
        });

        brakeButton.addActionListener(e -> {
            carC.brake(gasAmount);
        });

        turboOnButton.addActionListener(e -> {
            carC.turboOn();
        });

        turboOffButton.addActionListener(e -> {
            carC.turboOff();
        });

        leftButton.addActionListener(e -> {
            carC.turnLeft();
        });

        rightButton.addActionListener(e -> {
            carC.turnRight();
        });

        addCarButton.addActionListener(e -> {
            carC.addCar();
        });

        removeCarButton.addActionListener(e -> {
            carC.removeCar();
        });

        startButton.addActionListener(e -> {
            carC.startAllCars();
        });

        stopButton.addActionListener(e -> {
            carC.stopAllCars();
        });

        this.pack();

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        this.setLocation(
                dim.width / 2 - this.getSize().width / 2,
                dim.height / 2 - this.getSize().height / 2
        );

        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}