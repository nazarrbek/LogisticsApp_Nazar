package logistics;
import gui.*;
public class Main {
    public static void main(String[] args) {
        // Factory Method
        TransportFactory logistics = new RoadLogistics();
        logistics.planDelivery();

        logistics = new SeaLogistics();
        logistics.planDelivery();

        // Abstract Factory
        gui.GUIFactory factory = new gui.WinFactory();
        factory.createButton().paint();
        factory.createCheckbox().paint();

        factory = new gui.MacFactory();
        factory.createButton().paint();
        factory.createCheckbox().paint();
    }
}