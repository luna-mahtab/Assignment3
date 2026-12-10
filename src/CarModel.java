import java.util.ArrayList;

public class CarModel {
    private ArrayList<Car> cars = new ArrayList<>();
    private final int worldWidth;
    private final int worldHeight;
    public CarModel(int worldWidth, int worldHeight){
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
    }

    void addCar(Car car) {
        cars.add(car);
    }

    ArrayList<Car> getCars(){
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
    }


    void gas(int amount) {
        // TODO adapt to your needs
        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }

    }

    void brake(int amount) {
        double brakeAmount = ((double) amount) / 100;

        for (Car car : cars) {
            car.brake(brakeAmount);
        }
    }

    void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    void turnRight(){
        for (Car car : cars){
            car.turnRight();
        }
    }

    void startAllCars() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    void stopAllCars(){
        for(Car car: cars) {
            car.stopEngine();
        }
    }

    void turboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                Turbo turbo = (Turbo) car;
                turbo.setTurboOn();
            }
        }
    }

    void turboOff(){
        for (Car car : cars){
            if (car instanceof Turbo){
                Turbo turbo = (Turbo) car;
                turbo.setTurboOff();
            }
        }
    }
}
