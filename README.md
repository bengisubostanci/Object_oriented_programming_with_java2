# Object-Oriented Programming with Java: IoT Simulation

This repository contains a Java-based IoT (Internet of Things) simulation designed to practice and demonstrate core Object-Oriented Programming (OOP) concepts. The project models a smart home environment where various devices interact through shared interfaces and base classes.

## 🚀 OOP Concepts Demonstrated

This project serves as a practical showcase for the following foundational OOP pillars and techniques:

*   **Encapsulation:** Device states (like power status, brightness, or temperature) are kept private and modified safely only through public getter and setter methods.
*   **Inheritance:** Specialized smart devices (`SmartLight`, `SmartThermostat`) inherit core attributes and lifecycle methods from a central `Device` abstraction.
*   **Abstraction:** Core device behaviors are defined using an abstract class (`Device`) and a contract-driven interface (`Connectable`).
*   **Polymorphism (Upcasting & Downcasting):** 
    *   **Upcasting:** Treating specific smart devices uniformly as generic `Device` or `Connectable` objects (e.g., storing them in a single network array).
    *   **Downcasting:** Safely casting a generic `Device` reference back to its specific subclass (using `instanceof`) to access unique features like adjusting a thermostat's temperature.

---

## 🏗️ Architecture & Class Structure

The project is structured around a flexible hierarchy to simulate how real-world smart home ecosystems operate:

### 1. `Connectable` (Interface)
Defines the network contract for any device that can connect to the internet.
*   Methods: `connectToWifi()`, `disconnectFromWifi()`.

### 2. `Device` (Abstract Class)
The base blueprint for all IoT items. It holds common properties like `deviceName` and `isActive`, alongside concrete methods for power control and abstract methods for status reporting.

### 3. `SmartLight` (Subclass)
Inherits from `Device` and implements `Connectable`.
*   **Unique Attributes:** `brightnessLevel` (0-100%).
*   **Specific Behavior:** Dimming controls and color status.

### 4. `SmartThermostat` (Subclass)
Inherits from `Device` and implements `Connectable`.
*   **Unique Attributes:** `targetTemperature` (Celsius).
*   **Specific Behavior:** Temperature regulation controls.

---

## 💻 Getting Started

### Prerequisites
*   Java Development Kit (JDK) 8 or higher
*   Any Java IDE (IntelliJ IDEA, Eclipse, VS Code) or terminal

### Running the Simulation
1. Clone the repository:
   ``bash
   git clone [https://github.com/your-username/Object_oriented_programming_with_java2.git](https://github.com/your-username/Object_oriented_programming_with_java2.git)

   Navigate to the project directory and compile the source files:
   javac *.java
   Run the main application execution class (usually containing the main method):
   java Main
