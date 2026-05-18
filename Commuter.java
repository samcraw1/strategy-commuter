// ╔══════════════════════════════════════════════════════════╗
// ║  CONTEXT CLASS — holds a strategy + uses it.             ║
// ║  Doesn't know WHICH strategy is plugged in. Doesn't care.║
// ║  Just calls .commute() on whatever it was given.         ║
// ╚══════════════════════════════════════════════════════════╝
public class Commuter {

    // Field type is the INTERFACE → can hold ANY implementation
    private TransportStrategy strategy;

    // Setter lets us swap the strategy at runtime
    public void setStrategy(TransportStrategy strategy) {
        this.strategy = strategy;
    }

    // Delegates to whatever strategy is currently set
    public void goToWork() {
        strategy.commute();
    }
}
