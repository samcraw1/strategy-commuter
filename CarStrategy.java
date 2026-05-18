// ╔══════════════════════════════════════════════════════════╗
// ║  CONCRETE STRATEGY — one way to commute.                 ║
// ║  Implements TransportStrategy → fills in commute().      ║
// ╚══════════════════════════════════════════════════════════╝
public class CarStrategy implements TransportStrategy {

    @Override
    public void commute() {
        System.out.println("Driving a car to work.");
    }
}
