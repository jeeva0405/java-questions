import java.util.Scanner;
class laptop {
    String name = "";
    String processor = "";
    int ram = 16;
    int price = 0;

    // toString method for proper object printing
    public String toString() {
        return "Laptop Name: " + name + "\nProcessor: " + processor + "\nRAM: " + ram + "GB\nPrice: Rs." + price;
    }

    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the laptop name (lennova/hp/asus):");
        String lap = scan.nextLine();

        laptop lap1 = new laptop();
        lap1.name = "lennova";
        lap1.processor = "intel";
        lap1.ram = 32;
        lap1.price = 40000;

        laptop lap2 = new laptop();
        lap2.name = "hp";
        lap2.processor = "intel";
        lap2.ram = 16;
        lap2.price = 50000;

        laptop lap3 = new laptop();
        lap3.name = "asus";
        lap3.processor = "intel";
        lap3.ram = 16;
        lap3.price = 60000;

        if (lap.equals(lap1.name)) {
            System.out.println("Laptop specification:");
            System.out.println(lap1);
        } else if (lap.equals(lap2.name)) {
            System.out.println("Laptop specification:");
            System.out.println(lap2);
        } else if (lap.equals(lap3.name)) {
            System.out.println("Laptop specification:");
            System.out.println(lap3);
        } else {
            System.out.println("Laptop not found.");
        }
    }
}