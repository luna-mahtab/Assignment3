import javax.swing.SwingUtilities;

void main() {
    SwingUtilities.invokeLater(() -> {
        CarModel model = new CarModel(800, 560);
        CarController cc = new CarController(model);

        CarView view = new CarView("CarSim 1.0", cc);
        model.addListener(view);

        model.addCar(new Volvo240());

        Saab95 saab = new Saab95();
        saab.setPosition(0, 100);
        model.addCar(saab);

        cc.startTimer();
    });
}