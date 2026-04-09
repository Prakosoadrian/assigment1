import java.util.Scanner;

public class SmartCitySystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            // Menu
            System.out.println("======================================");
            System.out.println("Welcome to Smart City Management System");
            System.out.println("1. Add New Building");
            System.out.println("2. View All Buildings");
            System.out.println("3. Exit");
            System.out.print("Please select an option: ");
            pilihan = input.nextInt();
            input.nextLine(); // buang newline

            switch (pilihan) {
                case 1:
                    // Input data gedung
                    System.out.print("Enter Building Name: ");
                    String nama = input.nextLine();

                    System.out.print("Enter Building Address: ");
                    String alamat = input.nextLine();

                    System.out.print("Enter Number of Floors: ");
                    int lantai = input.nextInt();

                    // Output data
                    System.out.println("\n==============================");
                    System.out.println("Building Name: " + nama);
                    System.out.println("Building Address: " + alamat);
                    System.out.println("Number of Floors: " + lantai);
                    System.out.println("==============================");
                    System.out.println("Building added successfully!\n");
                    break;

                case 2:
                    // Dummy
                    System.out.println("\nComing Soon...\n");
                    break;

                case 3:
                    System.out.println("\nExiting program...");
                    break;

                default:
                    System.out.println("\nInvalid option!\n");
            }

        } while (pilihan != 3);

        input.close();
    }
}