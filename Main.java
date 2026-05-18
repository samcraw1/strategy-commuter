// ╔══════════════════════════════════════════════════════════╗
// ║  DEMO — one Commuter, four strategies.                   ║
// ║  Same goToWork() call, four different behaviors.         ║
// ╚══════════════════════════════════════════════════════════╝
public class Main {

    public static void main(String[] args) {
        Commuter commuter = new Commuter();

        // Same commuter, different strategy each call
        commuter.setStrategy(new CarStrategy());
        commuter.goToWork();

        commuter.setStrategy(new BikeStrategy());
        commuter.goToWork();

        commuter.setStrategy(new BusStrategy());
        commuter.goToWork();

        commuter.setStrategy(new WalkStrategy());
        commuter.goToWork();
    }
}
