/*
 * Scenario: Smart Home Automation System
 *
 * A company develops a smart home system that controls
 * different electronic devices remotely.
 *
 * Requirements:
 * 1. SmartDevice is an abstract class containing common device details.
 * 2. Private variables are used to achieve encapsulation.
 * 3. Getters and setters provide controlled access to device details.
 * 4. SmartLight, SmartAC and SecurityCamera inherit SmartDevice.
 * 5. Each subclass overrides turnOn() and turnOff().
 * 6. Runtime polymorphism is demonstrated using SmartDevice references.
 */

abstract class SmartDevice {

    // Private variables for data hiding.
    private int deviceId;
    private String deviceName;
    private boolean isPoweredOn;

    // Constructor to initialize device details.
    public SmartDevice(int deviceId, String deviceName) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.isPoweredOn = false;
    }

    // Getters and setters for encapsulation.
    public int getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public String getDeviceName() {
        return deviceName;
    }

    public void setDeviceName(String deviceName) {
        this.deviceName = deviceName;
    }

    public boolean isPoweredOn() {
        return isPoweredOn;
    }

    public void setPoweredOn(boolean poweredOn) {
        isPoweredOn = poweredOn;
    }

    // Abstract methods implemented by subclasses.
    public abstract void turnOn();

    public abstract void turnOff();

    // Common method to display device information.
    public void displayStatus() {
        System.out.println("Device ID: " + deviceId);
        System.out.println("Device Name: " + deviceName);
        System.out.println("Power Status: " +
                (isPoweredOn ? "ON" : "OFF"));
    }
}

// Smart Light implementation.
class SmartLight extends SmartDevice {

    public SmartLight(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        setPoweredOn(true);
        System.out.println("Smart Light is ON");
    }

    @Override
    public void turnOff() {
        setPoweredOn(false);
        System.out.println("Smart Light is OFF");
    }
}

// Smart AC implementation.
class SmartAC extends SmartDevice {

    public SmartAC(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        setPoweredOn(true);
        System.out.println("Smart AC is ON");
    }

    @Override
    public void turnOff() {
        setPoweredOn(false);
        System.out.println("Smart AC is OFF");
    }
}

// Security Camera implementation.
class SecurityCamera extends SmartDevice {

    public SecurityCamera(int id, String name) {
        super(id, name);
    }

    @Override
    public void turnOn() {
        setPoweredOn(true);
        System.out.println("Security Camera is ON");
    }

    @Override
    public void turnOff() {
        setPoweredOn(false);
        System.out.println("Security Camera is OFF");
    }
}

// Main class.
public class SmartHomeSystem {

    public static void main(String[] args) {

        // Parent class references hold different child objects.
        SmartDevice device1 = new SmartLight(101, "Living Room Light");
        SmartDevice device2 = new SmartAC(102, "Bedroom AC");
        SmartDevice device3 = new SecurityCamera(103, "Main Gate Camera");

        // Store all devices in a parent class array.
        SmartDevice[] devices = {device1, device2, device3};

        System.out.println("===== TURNING ON ALL DEVICES =====");

        // Runtime polymorphism calls the appropriate subclass method.
        for (SmartDevice device : devices) {
            device.turnOn();
        }

        System.out.println("\n===== DEVICE STATUS =====");

        for (SmartDevice device : devices) {
            device.displayStatus();
            System.out.println();
        }

        System.out.println("===== TURNING OFF ALL DEVICES =====");

        for (SmartDevice device : devices) {
            device.turnOff();
        }

        System.out.println("\n===== FINAL DEVICE STATUS =====");

        for (SmartDevice device : devices) {
            device.displayStatus();
            System.out.println();
        }
    }
}