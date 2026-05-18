# Strategy Pattern — Commuter Example

A minimal Java implementation of the **Strategy design pattern** (Gang of Four, behavioral).

The classic example: a `Commuter` who needs to get to work, but can pick a different transport strategy at runtime — car, bus, bike, or walk. The Commuter doesn't care WHICH strategy is plugged in. It just calls `commute()` on whatever it was given.

## The pattern in one sentence

> Define a family of interchangeable algorithms behind a common interface. Pick which one to use at runtime. Code depends on the INTERFACE, not the implementation.

## Files

```
strategy-commuter/
├── TransportStrategy.java   ← INTERFACE (contract — every strategy must implement commute())
├── CarStrategy.java         ← concrete strategy
├── BusStrategy.java         ← concrete strategy
├── BikeStrategy.java        ← concrete strategy
├── WalkStrategy.java        ← concrete strategy (added after the fact — open/closed principle in action)
├── Commuter.java            ← CONTEXT (holds + uses a strategy via the interface)
└── Main.java                ← demo
```

## The magic line

In `Commuter.java`:

```java
private TransportStrategy strategy;        // ← INTERFACE type
```

By typing the field as the interface (not a concrete class), the `Commuter` can hold ANY strategy. Adding `WalkStrategy` later required ZERO changes to Commuter or any existing strategy — that's the **open/closed principle**.

## Run it

```bash
javac *.java
java Main
```

Output:

```
Driving a car to work.
Riding a bike to work.
Taking the bus to work.
Walking to work.
```

One `Commuter` object, four different commutes. No if/else chains anywhere.

## When to use Strategy in real code

- Different sort algorithms (quick vs merge vs bubble)
- Different payment processors (credit / PayPal / crypto)
- Different data sources (production database vs in-memory mock for tests)
- Anywhere you'd write `if (type == "X") doThis() else if (type == "Y") doThat()` — that's Strategy waiting to be applied

## Tech

- Java 25 (works on Java 11+)
- No external dependencies
- ~50 lines total across all 7 files
