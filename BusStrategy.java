// ╔══════════════════════════════════════════════════════════╗
// ║  CONCRETE STRATEGY — bus version of commute()            ║
// ╚══════════════════════════════════════════════════════════╝
public class BusStrategy implements TransportStrategy {

    @Override
    public void commute() {
        System.out.println("Taking the bus to work.");
    }
}
