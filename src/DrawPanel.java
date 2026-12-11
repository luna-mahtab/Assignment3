import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.util.ArrayList;

public class DrawPanel extends JPanel {
// This panel represents the animated part of the view with the car images.
    private ArrayList<Car> cars = new ArrayList<>();
    public void setCars(ArrayList<Car> cars){
        this.cars = cars;
    }

    // Just a single image, TODO: Generalize
    BufferedImage volvoImage;
    // To keep track of a single car's position

    BufferedImage saabImage;


    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        // Print an error message in case file is not found with a try/catch block
        try {
            // You can remove the "pics" part if running outside of IntelliJ and
            // everything is in the same folder.
            // volvoImage = ImageIO.read(new File("Volvo240.jpg"));
            volvoImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Volvo240.jpg"));
            saabImage = ImageIO.read(DrawPanel.class.getResourceAsStream("pics/Saab95.jpg"));
        } catch (IOException ex)
        {
            ex.printStackTrace();
        }
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Car car: cars) {
            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            if (car.getModelName().equals("Volvo240")) {
                g.drawImage(volvoImage, x, y, null);
            }
            else if (car.getModelName().equals("Saab95")) {
                g.drawImage(saabImage, x, y, null);
            }
        }
    }
}
