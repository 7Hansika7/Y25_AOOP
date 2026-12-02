# Disaster Relief Resource Management

Project submitted for the partial fulfilment of grade for the course **Advanced Object Oriented Programming (25CS2205E)** in **A.Y. 2026–2027**.

---

## Project Details

- **Course:** Advanced Object Oriented Programming (`25CS2205E`)
- **Academic Year:** 2026–2027
- **Team Number:** 17
- **Section:** 4
- **Institution:** KLH (Deemed to be University), Bowrampet, Hyderabad-500043, Telangana, India

---

## Team Members

| Name | ID Number |
| :--- | :--- |
| G. Hansika Reddy | 2520030237 |
| B. Pemesh | 2520030388 |
| Anthony Nissy | 2520030064 |

---

## Project Guide

- **Name:** Dr. Ramya Krishna Dhulipalla
- **Designation:** Professor, Department of CSE
- **Institution:** KLH (Deemed to be University), Bowrampet, Hyderabad

---

## Abstract

Disaster response often fails not from a lack of supplies, but from unreliable bookkeeping—such as stock counted twice, a relief truck dispatched to two camps at once, or a retried request creating a duplicate shipment. This project designs and implements a **Disaster Relief Resource Management** system in Java where the object model itself prevents these errors. Relief centres, resources, incidents, volunteers, and shipments enforce their own invariants using immutable unit-aware quantity value objects, typed identifiers (`CenterId`, `ResourceId`, `IncidentId`, `ShipmentId`), sealed hierarchies, and an explicit shipment state machine. Resource allocation is defined via design-by-contract and verified across multiple strategies (`nearest-centre`, `priority-by-severity`, `fair-share`) using a shared contract-test suite.

To keep the system extensible and resilient, the domain is decoupled from infrastructure using ports and adapters with dependency inversion, and design patterns (Strategy, Factory, Builder, Observer, Decorator, Command) are applied with explicit cost-of-change justification. Failures are handled using a sealed failure taxonomy, idempotent requests, retries with backoff/jitter, a circuit breaker, and a saga with an outbox for multi-step operations. Under concurrent access, stock updates use atomic operations and optimistic versioning within `Relief Center` and `Shipment` aggregates, structured as a modular monolith across inventory, dispatch, volunteer, and notification bounded contexts and verified with contract, concurrency, architecture, and chaos tests.

---

## Course Concepts Applied

- **M1 Modelling I (CO1):** Invariant-enforcing entities and value objects, typed IDs, sealed hierarchies, defensive copying, `equals`/`hashCode` contract
- **M2 Modelling II (CO2):** Design by contract for `AllocationPolicy`, Liskov substitutability, contract tests with a saboteur
- **M3 Cost of Change (CO3):** Coupling and cohesion measures, SOLID, dependency inversion, patterns costed by axis of change
- **M4 Failure Design (CO4):** Failure taxonomy, idempotency, retries and circuit breaker, saga and outbox compensation, chaos test
- **M5 Runtime (CO5):** Safe concurrent stock updates, optimistic concurrency, aggregates as transaction boundaries, repository and unit of work
- **M6 Architecture at Scale (CO6):** Bounded contexts, capacity estimation, modular monolith, ADRs, UML class, sequence, and state diagrams

---

## Folder Contents

- `ABSTRACT.pdf` — Project abstract document
- `PPT.pptx` — Project presentation
