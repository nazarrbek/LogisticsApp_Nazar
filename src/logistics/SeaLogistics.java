package logistics;
public class SeaLogistics extends TransportFactory {
    @Override
    public Transport createTransport() {
        return new Ship();
    }
}