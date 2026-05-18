// ╔══════════════════════════════════════════════════════════╗
// ║  CONCRETE STRATEGY — walk version of commute()           ║
// ║  Added later without touching any existing file —        ║
// ║  open/closed principle in action.                        ║
// ╚══════════════════════════════════════════════════════════╝
public class WalkStrategy implements TransportStrategy {

    @Override
    public void commute() {
        System.out.println("Walking to work.");
    }
}
