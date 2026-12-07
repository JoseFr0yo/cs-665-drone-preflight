CS665 - Software Design & Patterns<br>
Name: Jose Andres Leal<br>
Date: 12/06/2026<br>
Assignment: Final Class Project

# Pre-flight Safety Check for Drones

## Project overview

When a pilot wants to takeoff at a location, they need to confirm that they are doing it safely. To fly safely, pilots need to ensure that their drone is properly charged, they have enough GPS connection, wind conditions are not too strong, and that they are not attempting to take off in restricted airspace

The goal of this project is to automate the check process, a drone's condition is described by `DroneStatus` which is passed through a **chain** of pre-flight checks

The chain is as follows:
- Battery
- GPS
- Wind
- Airspace

If it passes all the checks, then it is cleared for takeoff. Otherwise, the chain is stopped as soon as the first check is failed<br>

When a check fails, it restricts takeoff and provides a reason<br>

There are two drone types **FPV** and **Cinematic**. The only difference between the two is that FPV drones do not require GPS to fly as they are flown manually, and do not require GPS to stay in place while hovering<br>

The values that block takeoff for each check (Concrete handlers):
- `BatteryCheck`: Battery below 30% (30 is accepted)
- `GpsCheck`: Less than 2 GPS satellites (ignored for FPV)
- `WindCheck`: Wind is above 20 mph
- `AirspaceCheck`: If the drone is inside a no-fly zone (bool:true)

## GitHub Repository Link

https://github.com/JoseFr0yo/cs-665-drone-preflight

## Implementation

I chose to use two patterns which we did not cover in class:
- Chain of responsibility
- Builder

### 1. Chain of Responsibility Pattern

#### Why the Chain of Responsibility Pattern?

The **Chain of Responsibility** pattern passes a request to a line of handlers where each one decides whether:
1. Stops and returns a result
2. Passes it to the next handler in the chain

The sender only has to pass a request to the first handler, and does not need to know the order, or how many checks are in the chain.<br>

Since a pre-flight check is a sequence of rules where only one of them is required to restrict take-off. The Chain of Responsibility pattern simplifies this project because Main only interacts with the first check in the chain, which makes implementing a new check significantly easier. The chain essentially replaces what would be a long if / else method

#### Use of Chain of Responsibility in my project

`PreflightCheck` is an abstract handler. The way it works is that every check in the chain has a reference to the `next` check. When it calls `check(status)` the current check in the chain applies its rule. If it fails the check, then a failing `CheckResult` is returned and the chain stops. If it passes, the status is passed onto the next check in the chain

- **PreflightCheck:** The abstract handler, holds a link to the next
- **Main:** Is the client that sends a request to the first handler
- **BatteryCheck:** Concrete handler with its own rule
- **GpsCheck:** Concrete handler with its own rule
- **WindCheck:** Concrete handler with its own rule
- **AirspaceCheck:** Concrete handler with its own rule
- **DroneStatus:** is the request that is passed through the chain

### 2. Builder Pattern

#### Why the Builder Pattern?

The **Builder** pattern separates a complex object from the object itself. Instead of having to call a constructor with a lot of arguments, each value is set by name one step at a time, and called with build(). Where build() validates each value and returns the completed object.<br>

#### Use of Builder in my project

`DroneStatus` which is the complex object, has five fields. The builder names each value, and fills in optional values using defaults set, validating them in `build()` before the object is created.<br>

Since `DroneStatus`'s constructor is private, the only way to create an object is by using the builder, resulting in an immutable object.

- **DroneStatus:** The complex object
- **DroneStatus.Builder:** One step at a time gathers the values and creates the object
- **DroneType:** is a required value that must be passed to the Builder constructor
- **battery, GPS, etc...:** Are optional values given a default when not provided
- **build():** Validates the values and returns the completed immutable object

### 3. Template Method

The Template Method was used in the Chain pattern to keep the chain traversal logic in a single place. It does this by assign fixed steps of a process to the parent class, and the subclasses can add the steps that can change.

- **PreflightCheck.check():** Defines fixed steps
- **inspect():** Data provided by the subclasses
- **BatteryCheck:** Concrete class that fill steps
- **GpsCheck:** Concrete class that fill steps
- **WindCheck:** Concrete class that fill steps
- **AirspaceCheck:** Concrete class that fill steps

### Implementing / Removing: Checks, Types or Constants

#### Adding a new check
To add a new check I would simply create a new `PreflightCheck` subclass. The subclass needs to implement an inspect() method (its own safety rule), and link it to the chain

#### Removing a check
I would only have to edit the line that builds the chain in `Main.java`

#### New drone type
Add the drone type as an enum value in `DroneType.java`. The only consideration to keep in mind is if checks need to handle that type of drone differently, just like FPV does not need GPS to takeoff

#### Modifying safety limit
Changing the constant value in said check

### Keeping the code readable

- Each class has one responsibility:
    - checks have one rule
    - DroneStatus only holds data
    - CheckResult describes outcomes
- Javadoc and Google Java Style Guide for format

### Avoiding duplicate code

- I used the Template Method to implement the Chain traversal logic, that way it's only written once in `PreflightCheck.check()`. If I had not used the Template Method each check would have to repeat the same code to either stop, or call the next check
- `PreflightCheck.chain()` allows for any number of checks to be in a call, so that `Main` does not have to repeatedly make calls
- All validation for the status of a drone is in `DroneStatus.Builder.build()`
- `Main` uses a single runScenario() method to run the demos for the presentation

## UML Class Diagram

![UML Class Diagram](uml.png)

## Prerequisites

- Java 25 JDK
- Apache Maven 3.9 or newer

Check your environment with:

```bash
java -version
mvn -version
```

If Maven reports an older Java version, update `JAVA_HOME` and `PATH` so Maven uses JDK 25. For example on macOS:

```bash
export JAVA_HOME="$(/usr/libexec/java_home -v 25)"
export PATH="$JAVA_HOME/bin:$PATH"
mvn -version
```

## Build and run

Compile the project:

```bash
mvn clean compile
```

Run the unit tests:

```bash
mvn clean test
```

Run the Demo

```bash
mvn exec:java
```

Launch the SpotBugs GUI:

```bash
mvn spotbugs:gui
```

Generate the Checkstyle report:

```bash
mvn checkstyle:checkstyle
```

## References

- Java Design Patterns: https://java-design-patterns.com/
