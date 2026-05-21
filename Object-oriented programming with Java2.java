public interface Connectable {
    // All smart devices have the ability to connect to the internet.
    void connectToWifi(String networkName);
}

public abstract class Device {
    private String deviceId;
    private String name;
    private boolean isOn;

    // Constructor
    public Device(String deviceId, String name) {
        this.deviceId = deviceId;
        this.name = name;
        this.isOn = false; //Devices start off by default
    }

    // Encapsulation (Getters & Setters)
    public String getName() { return name; }
    public boolean isOn() { return isOn; }
    
    public void turnOn() { 
        this.isOn = true; 
        System.out.println(name + " is now turned ON.");
    }
    
    public void turnOff() { 
        this.isOn = false; 
        System.out.println(name + " is now turned OFF.");
    }

    // Abstraction: Each device operates on a different principle of energy consumption.
    public abstract void performAction();

    @Override
    public String toString() {
        return "Device ID: " + deviceId + " | Name: " + name + " | Status: " + (isOn ? "Active" : "Passive");
    }

    public class SmartLight extends Device implements Connectable {
    private int brightness; // light intensity (% 0-100)

    public SmartLight(String deviceId, String name) {
        super(deviceId, name);
        this.brightness = 50; // default brightness
    }

    // A unique method exclusive to SmartLight.
    public void setBrightness(int brightness) {
        this.brightness = brightness;
        System.out.println(getName() + " brightness set to " + brightness + "%.");
    }

    // Polymorphism of the abstract method
    @Override
    public void performAction() {
        if (isOn()) {
            System.out.println("[LIGHT] Illuminating the room at " + brightness + "% brightness.");
        } else {
            System.out.println("[LIGHT] Cannot illuminate. Light is OFF.");
        }
    }

    // Overriding the interface method
    @Override
    public void connectToWifi(String networkName) {
        System.out.println(getName() + " successfully connected to Wi-Fi: " + networkName);
    }


    public class SmartThermostat extends Device implements Connectable {
    private double targetTemperature;

    public SmartThermostat(String deviceId, String name) {
        super(deviceId, name);
        this.targetTemperature = 22.0; // default temperature
    }

    // A unique method exclusive to SmartThermostat.
    public void setTemperature(double temperature) {
        this.targetTemperature = temperature;
        System.out.println(getName() + " target temperature updated to " + temperature + "°C.");
    }

    // Polymorphism of the abstract method
    @Override
    public void performAction() {
        if (isOn()) {
            System.out.println("[THERMOSTAT] Adjusting HVAC system to reach " + targetTemperature + "°C.");
        } else {
            System.out.println("[THERMOSTAT] HVAC is idle. Thermostat is OFF.");
        }
    }

    // Overriding the interface method
    @Override
    public void connectToWifi(String networkName) {
        System.out.println(getName() + " secured a handshake with Wi-Fi: " + networkName);
    }


    public class SmartHomeHub {
    public static void main(String[] args) {
        
       
        //We create an array of abstract class type and upcast the subclasses into it
        Device[] homeDevices = new Device[3];
        homeDevices[0] = new SmartLight("LGT-01", "Living Room Bulb");
        homeDevices[1] = new SmartThermostat("TMS-02", "Nest Thermostat");
        homeDevices[2] = new SmartLight("LGT-02", "Kitchen LED");

        System.out.println("=== STAGE 1: Turning On and Initializing All Devices ===");
        for (Device device : homeDevices) {
            System.out.println(device.toString()); // Overridden
            device.turnOn();                       // metot
            device.performAction();                // Polimorfik 
            System.out.println("-------------------------------------------");
        }

        System.out.println("\n=== STAGE 2: Network Connectivity (Interface & Upcasting) ===");
       
        for (Device device : homeDevices) {
            if (device instanceof Connectable) {
                Connectable networkDevice = (Connectable) device; // Interface'e Upcasting / Casting
                networkDevice.connectToWifi("Home_5G_Network");
            }
        }

        System.out.println("\n=== STAGE 3: Advanced Controls (Downcasting) ===");
        
        for (Device device : homeDevices) {
            if (device instanceof SmartLight) {
                
                SmartLight light = (SmartLight) device;
                light.setBrightness(85);
                light.performAction();
            } else if (device instanceof SmartThermostat) {
                
                SmartThermostat thermostat = (SmartThermostat) device;
                thermostat.setTemperature(24.5);
                thermostat.performAction();
            }
        }
    }
}
}
}
}

