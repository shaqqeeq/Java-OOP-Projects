public class Device {
    private static int deviceCount;

    static {
        deviceCount = 100; // inventory already holds 100 devices
    }

    private String deviceId;
    private String deviceType;

    public Device(String deviceId, String deviceType) {
        this.deviceId = deviceId;
        this.deviceType = deviceType;
        deviceCount++;
    }

    public static void displayDeviceCount() {
        System.out.println("Devices registered: " + deviceCount);
    }

    public void displayInfo() {
        System.out.println("Device ID: " + deviceId + ", Type: " + deviceType);
    }
}
