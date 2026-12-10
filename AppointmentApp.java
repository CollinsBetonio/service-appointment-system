import java.util.Scanner;

// This is the MAIN class. The program starts here.
public class AppointmentApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ARRAY of Service. It holds Basic AND Premium services (POLYMORPHISM).
        Service[] services = new Service[4];
        services[0] = new BasicService("S01", "Haircut", 150, 30);
        services[1] = new BasicService("S02", "Shave", 100, 20);
        services[2] = new PremiumService("S03", "Hair Color", 500, 90);
        services[3] = new PremiumService("S04", "Spa Package", 800, 120);

        Service lastBooked = null;   // remembers where the latest booking was made
        int choice = -1;

        // MENU LOOP: keeps repeating until the user types 0
        while (choice != 0) {
            System.out.println("\n[1] View services");
            System.out.println("[2] Book appointment");
            System.out.println("[3] Cancel last booking");
            System.out.println("[0] Exit");
            System.out.print("Choose: ");

            // If the user types letters, show a message instead of crashing
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please type a number.");
                continue;   // go back to the top of the loop
            }

            if (choice == 1) {
                // Each service prints itself. Same call, different objects.
                for (int i = 0; i < services.length; i++) {
                    services[i].showInfo();
                }

            } else if (choice == 2) {

                // STEP 1: ask which service and find it in the array
                System.out.print("Enter service code: ");
                String code = sc.nextLine().trim();

                Service found = null;
                for (int i = 0; i < services.length; i++) {
                    if (services[i].getCode().equalsIgnoreCase(code)) {
                        found = services[i];
                    }
                }

                if (found == null) {
                    System.out.println("That service code does not exist.");
                    continue;
                }

                // STEP 2: ask which slot (1 to 4)
                System.out.print("Enter slot number (1-" + Service.SLOT_TIMES.length + "): ");
                int slot;
                try {
                    slot = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please type a number.");
                    continue;
                }

                if (slot < 1 || slot > Service.SLOT_TIMES.length) {
                    System.out.println("Invalid slot number.");
                    continue;
                }

                if (found.isTaken(slot - 1)) {
                    System.out.println("That slot is already taken.");
                    continue;
                }

                // STEP 3: ask the customer name
                System.out.print("Customer name: ");
                String customer = sc.nextLine().trim();

                if (customer.equals("")) {
                    System.out.println("Customer name cannot be empty.");
                    continue;
                }

                // STEP 4: book it using the interface-type reference
                Schedulable s = found;
                boolean booked = s.book(slot - 1);   // Open -> Taken

                if (!booked) {
                    System.out.println("Booking failed.");
                    continue;
                }

                found.setCustomer(slot - 1, customer);
                lastBooked = found;

                // STEP 5: print the appointment summary with the fee
                System.out.println("\n----- APPOINTMENT SUMMARY -----");
                System.out.println("Service:  " + found.getName());
                System.out.println("Time:     " + Service.SLOT_TIMES[slot - 1]
                        + " (" + found.getDuration() + " min)");
                System.out.println("Customer: " + customer);
                System.out.printf("Base fee: PHP %.2f%n", found.getBaseFee());
                System.out.printf("TOTAL:    PHP %.2f%n", found.computeFee());
                System.out.println("-------------------------------");

            } else if (choice == 3) {
                if (lastBooked == null) {
                    System.out.println("There is no booking to cancel.");
                } else {
                    Schedulable s = lastBooked;
                    s.cancel();   // Taken -> Open
                    System.out.println("Last booking for " + lastBooked.getName() + " was cancelled.");
                    lastBooked = null;
                }

            } else if (choice != 0) {
                System.out.println("Wrong number. Pick 1, 2, 3 or 0.");
            }
        }

        System.out.println("Goodbye!");
    }
}
