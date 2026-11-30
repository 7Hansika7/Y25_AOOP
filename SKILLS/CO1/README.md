# Advanced Object-Oriented Programming (25CS2205E)
## Code Repository & Document Code Index

This folder contains all the code implementations, examples, invariant tests, doorway patterns, collections demos, and practical case studies extracted from the AOOP course document. Each code block has been placed in its own standalone Java file.

---

### File Index & Summary

| File Name | Topic / Section | Description |
| :--- | :--- | :--- |
| `01_BasicParkingSpot.java` | Waypoint Case Study | Initial unencapsulated `ParkingSpot` class with basic attributes and `Main` test. |
| `02_EncapsulatedParkingSpot.java` | Encapsulation & Validation | Protected `ParkingSpot` with private fields, positive ID validation, and parking state check. |
| `03_SingleFieldInvariant_WithoutValidation.java` | Invariants | Demonstrates broken invariant where an unvalidated field accepts invalid negative ID (`-101`). |
| `04_SingleFieldInvariant_WithValidation.java` | Invariants | Correct implementation with constructor validation (`spotId > 0`) rejecting invalid values. |
| `05_MultiFieldInvariant_ParkingSpot.java` | Multi-field Invariants | Enforces relationship between availability and vehicle number (`available <=> vehicleNumber == null`). |
| `06_TemporalInvariant_Booking.java` | Temporal Invariants | Enforces state transition lifecycle over time (`CREATED` -> `CONFIRMED` -> `ACTIVE` -> `COMPLETED`). |
| `07_Doorway1_PublicSetters.java` | Doorway 1 | Demonstrates how public setters bypass constructor validation and break object invariants. |
| `08_Doorway2_EscapingReferences.java` | Doorway 2 | Demonstrates escaping mutable reference vulnerability and fix with defensive copying (`List.copyOf()`). |
| `09_Doorway3_MutableElementsInImmutableCollections.java` | Doorway 3 | Demonstrates that immutable collections (`List.of`) do not protect internal mutable element objects. |
| `10_Doorway4_ConstructorsThatValidateNothing.java` | Doorway 4 | Comparison between weak constructors accepting invalid payments vs validated constructors. |
| `11_Doorway5_EqualityThatLies.java` | Doorway 5 | Implementing logical business identity equality using `equals()` and `hashCode()` based on `spotId`. |
| `12_TellDontAsk.java` | Tell, Don't Ask Principle | Contrasting external state manipulation ("Ask") with internal method execution ("Tell"). |
| `13_MoneyIsNotANumber.java` | Money Representation | Demonstrates binary floating-point representation rounding errors (`0.1 + 0.2 = 0.30000000000000004`). |
| `14_CurrencyAwareMoney.java` | Immutable Money Class | Currency-aware, immutable `Money` class storing amounts in paise as `long`. |
| `15_DefensiveCopying_Without.java` | Defensive Copying | Shows risk when a class directly exposes its internal collection reference to external mutation. |
| `16_DefensiveCopying_With.java` | Defensive Copying | Secure implementation using copy in constructor and `List.copyOf()` in getter. |
| `17_TypedIDs_Problem.java` | Typed IDs | Demonstrates bugs caused by using raw primitive `int` IDs (accidental parameter substitution). |
| `18_TypedIDs_Solution.java` | Typed IDs | Strong typing using Java `record` (`CustomerId`, `BookingId`, `ParkingSpotId`) preventing misuse at compile time. |
| `19_IllegalStates_Incorrect.java` | Illegal States | Anti-pattern allowing invalid combinations (`available = true` with vehicle assigned). |
| `20_IllegalStates_BetterImplementation.java` | Illegal States | Controlled transitions ensuring the system cannot enter or maintain illegal states. |
| `21_Collections_List.java` | Collections: List | Java `List` (`ArrayList`) example: preserves insertion order and supports duplicates. |
| `22_Collections_Set.java` | Collections: Set | Java `Set` (`HashSet`) example: ensures uniqueness (e.g., registered vehicles). |
| `23_Collections_Map.java` | Collections: Map | Java `Map` (`HashMap`) example: unique key to value mapping (e.g., booking records). |
| `24_Collections_Queue.java` | Collections: Queue | Java `Queue` (`LinkedList`) example: FIFO queue processing for waiting customers. |
| `25_Collections_MutableVsImmutable.java` | Collections: Mutability | Contrasting mutable collections (`ArrayList`) vs unmodifiable collections (`List.of`). |
| `26_WaypointDemo.java` | Practical Exercise - 1 | Complete, integrated end-to-end Waypoint platform simulating booking, validation, payment, and cancellation. |

---

### How to Compile and Run

To compile and run any of the files, navigate to this folder in your terminal and use standard `javac` and `java`:

```bash
cd ~/Downloads/AOOP_Course_Codes

# Example 1: Run the comprehensive Waypoint demonstration
javac 26_WaypointDemo.java
java WaypointDemo

# Example 2: Run any individual concept demo
javac 06_TemporalInvariant_Booking.java
java Booking
```
