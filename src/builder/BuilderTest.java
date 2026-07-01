package builder;

public class BuilderTest {

    public static void main(String[] args) {

        Computer gamingPC = new Computer.Builder()
                .setCpu("Intel Core i9")
                .setRam("32 GB")
                .setStorage("1 TB SSD")
                .setGraphicsCard("NVIDIA RTX 4080")
                .setOperatingSystem("Windows 11")
                .build();

        Computer officePC = new Computer.Builder()
                .setCpu("Intel Core i5")
                .setRam("16 GB")
                .setStorage("512 GB SSD")
                .setOperatingSystem("Windows 11")
                .build();

        gamingPC.displayConfiguration();

        officePC.displayConfiguration();
    }
}