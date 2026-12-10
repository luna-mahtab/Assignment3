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

            int panelWidth = frame.drawPanel.getWidth();
            int panelHeight = frame.drawPanel.getHeight();

            int carWidth;
            int carHeight;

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
