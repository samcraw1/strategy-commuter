// ╔══════════════════════════════════════════════════════════╗
// ║  CONCRETE STRATEGY — bike version of commute()           ║
// ╚══════════════════════════════════════════════════════════╝
public class BikeStrategy implements TransportStrategy {

    @Override
    public void commute() {
        System.out.println("Riding a bike to work.");
    }
}
