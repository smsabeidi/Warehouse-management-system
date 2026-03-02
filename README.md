# Warehouse Order Processing Simulation

A Java-based warehouse order management system that simulates order processing using custom data structures.

## Project Overview

This simulation processes warehouse orders minute-by-minute, prioritizing them by deadline and arrival time. Orders are managed through a priority queue, and late orders are tracked in a returns stack.

## Components

### Data Structures
- **MyStack**: Generic LIFO stack implementation (array-based)
- **MyPriorityQueue**: Priority queue with comparator-based ordering (sorted array)

### Order Management
- **Order**: Order data model with ID, deadline, and arrival time
- **OrderComparator**: Comparator for order prioritization logic

### Simulation
- **WarehouseSimulation**: Core simulation engine that processes orders

## Features

- **Priority-based order processing**: Orders with earlier deadlines ship first
- **Late order tracking**: Automatically identifies and tracks late shipments
- **Time-driven simulation**: Advances minute-by-minute
- **Capacity management**: Dynamic array growth up to maximum capacity (1000)

## How It Works

### Each Simulation Tick:
1. **Release**: One order enters the queue (if any remain)
2. **Ship**: Highest priority order ships (if queue not empty)
3. **Advance**: Time increments by one minute

### Priority Rules:
1. Earlier deadline = higher priority
2. If deadlines equal, earlier arrival = higher priority

### Late Detection:
An order is late if: `currentMinute > order.deadline`

## Usage

### Compile
```bash
javac *.java
```

### Run GUI
```bash
java WarehouseSwingApp
```

### Run Tests
```bash
java org.junit.runner.JUnitCore WareHouseGFATests
java org.junit.runner.JUnitCore MyStackPublicTest
java org.junit.runner.JUnitCore MyPriorityQueuePublicTest
java org.junit.runner.JUnitCore WarehouseSimulationPublicTest
```

## Example

**Input Orders:** `[A(dl=2), B(dl=1), C(dl=5)]`

```
t=0: Release A(dl=2,arr=0) → Ship A → On time
t=1: Release B(dl=1,arr=1) → Ship B → LATE (1 > 1)
t=2: Release C(dl=5,arr=2) → Ship C → On time
t=3: Simulation finished

Results: Arrived=3, Shipped=3, Late=1
```

## Implementation Details

### MyStack
- Default capacity: 10
- Maximum capacity: 1000
- Dynamic growth (doubles when full)
- Throws `IllegalArgumentException` for null items
- Throws `NoSuchElementException` when empty

### MyPriorityQueue
- Default capacity: 10
- Maximum capacity: 1000
- Maintains sorted order using comparator
- Binary search for insertion position
- Throws `IllegalArgumentException` for null items
- Throws `NoSuchElementException` when empty

### WarehouseSimulation
- Processes one order per minute
- Tracks: arrivals, shipments, late orders
- Stops when all orders processed

## File Structure

```
├── MyStack.java                      # LIFO stack implementation
├── MyPriorityQueue.java              # Priority queue implementation
├── Order.java                         # Order data model
├── OrderComparator.java               # Order priority logic
├── WarehouseSimulation.java           # Simulation engine
├── StackADT.java                      # Stack interface
├── PriorityQueueADT.java              # Priority queue interface
├── SimulationInterface.java           # Simulation interface
├── WarehouseSwingApp.java             # GUI application
├── MyStackPublicTest.java             # Stack tests
├── MyPriorityQueuePublicTest.java     # Priority queue tests
├── OrderComparatorPublicTest.java     # Comparator tests
├── WarehouseSimulationPublicTest.java # Simulation tests
└── WareHouseGFATests.java             # Minimum requirement tests
```

## Requirements

- Java 8 or higher
- JUnit 4 (for testing)

## License

Educational project
