package logistics;
public class RoadLogistics extends TransportFactory {
    @Override
    public Transport createTransport() {
        return new Truck();
    }
}