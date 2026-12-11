import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

/*
 * Forwards user commands to the Model and controls
 * the simulation timer.
 * View updates are handled through Model listeners.
 */
public class CarController {
    private final int delay = 50;
    private Timer timer = new Timer(delay, new TimerListener());

    private final CarModel model;
    private final Random random = new Random();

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

    void addCar() {
        Car car;

        if (random.nextBoolean()) {
            car = new Volvo240();
        } else {
            car = new Saab95();
        }

        // Initial positions fit the current 800 x 560 world.
        int index = model.getCars().size();
        int x = (index % 5) * 120;
        int y = 200 + (index / 5) * 100;

        car.setPosition(x, y);
        model.addCar(car);
    }

    void removeCar() {
        model.removeCar();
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