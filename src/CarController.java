import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;

    private final CarModel model;

    public CarController(CarModel model) {
        this.model = model;
    }

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            model.updateSimulation();
            frame.updateView(model.getCars());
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

    void turnRight(){
        model.turnRight();
        }

    void startAllCars() {
        model.startAllCars();
        }

    void stopAllCars(){
        model.stopAllCars();
        }

    void turboOn() {
        model.turboOn();
        }

    void turboOff(){
        model.turboOff();
    }
}
