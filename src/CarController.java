import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * Forwards user commands to the Model and controls
 * the simulation timer.
 * View updates are handled through Model listeners.
 */
public class CarController {
    // 50 milliseconds = 20 updates per second.
    private final int delay = 50;
    private Timer timer = new Timer(delay, new TimerListener());

    private final CarModel model;

    public CarController(CarModel model) {
        this.model = model;
    }

    public void startTimer() {
        this.timer.start();
    }

    private class TimerListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            model.updateSimulation();
        }
    }

    void gas(int amount) {
        model.gas(amount);
    }

    void brake(int amount) {
        model.brake(amount);
    }

    void turnLeft() {
        model.turnLeft();
    }

    void turnRight() {
        model.turnRight();
    }

    void startAllCars() {
        model.startAllCars();
    }

    void stopAllCars() {
        model.stopAllCars();
    }

    void turboOn() {
        model.turboOn();
    }

    void turboOff() {
        model.turboOff();
    }
}