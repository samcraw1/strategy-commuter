// ╔══════════════════════════════════════════════════════════╗
// ║  STRATEGY INTERFACE — the contract every transport       ║
// ║  type MUST satisfy. No body, just the shape.             ║
// ╚══════════════════════════════════════════════════════════╝
public interface TransportStrategy {

    // Each strategy describes HOW to commute.
    // No body — implementations fill it in.
    void commute();
}
