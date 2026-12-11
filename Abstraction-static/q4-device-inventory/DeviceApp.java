public class DeviceApp {
    public static void main(String[] args) {
        Device.displayDeviceCount();

        Device d1 = new Device("D-101", "Laptop");
        Device d2 = new Device("D-102", "Printer");
        Device d3 = new Device("D-103", "Router");

        d1.displayInfo();
        d2.displayInfo();
        d3.displayInfo();

        Device.displayDeviceCount();
    }
}
