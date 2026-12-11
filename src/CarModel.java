import java.util.ArrayList;

public class CarModel {
    private ArrayList<Car> cars = new ArrayList<>();
    private ArrayList<CarModelListener> listeners = new ArrayList<>();

    private static final int MAX_CARS = 10;

    private final int worldWidth;
    private final int worldHeight;

    public CarModel(int worldWidth, int worldHeight) {
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
    }

    public void addListener(CarModelListener listener) {
        if (!listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(CarModelListener listener) {
        listeners.remove(listener);
    }

    private void notifyListeners() {
        for (CarModelListener listener : new ArrayList<>(listeners)) {
            listener.modelChanged(getCars());
        }
    }

    void addCar(Car car) {
        if (cars.size() >= MAX_CARS) {
            return;
        }

        cars.add(car);
        notifyListeners();
    }

    void removeCar() {
        if (cars.isEmpty()) {
            return;
        }

        cars.remove(cars.size() - 1);
        notifyListeners();
    }

    ArrayList<Car> getCars() {
        return new ArrayList<>(cars);
    }

    public void updateSimulation() {
        for (Car car : cars) {
            car.move();

            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            int panelWidth = worldWidth;
            int panelHeight = worldHeight;

            int carWidth = car.getWidth();
            int carHeight = car.getHeight();

            if (x < 0 || x > panelWidth - carWidth
                    || y < 0 || y > panelHeight - carHeight) {
                car.stopEngine();

                x = Math.max(0, Math.min(x, panelWidth - carWidth));
                y = Math.max(0, Math.min(y, panelHeight - carHeight));

                car.setPosition(x, y);
                car.turnRight();
                car.turnRight();
                car.startEngine();
            }
        }

        notifyListeners();
    }

    void gas(int amount) {
        double gas = ((double) amount) / 100;

        for (Car car : cars) {
            car.gas(gas);
        }

        notifyListeners();
    }

    void brake(int amount) {
        double brakeAmount = ((double) amount) / 100;

        for (Car car : cars) {
            car.brake(brakeAmount);
        }

        notifyListeners();
    }

    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }

        notifyListeners();
    }

    void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }

        notifyListeners();
    }

    void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }

        notifyListeners();
    }

    void stopAllCars() {
        for (Car car : cars) {
            car.stopEngine();
        }

        notifyListeners();
    }

    void turboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                Turbo turbo = (Turbo) car;
                turbo.setTurboOn();
            }
        }

        notifyListeners();
    }

    void turboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                Turbo turbo = (Turbo) car;
                turbo.setTurboOff();
            }
        }

        notifyListeners();
    }
}