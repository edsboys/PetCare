import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Arrays; // Used for validating types
import java.util.List;
import java.util.Scanner;

public class PetCareScheduler {

    // Global collection
    private static List<Pet> petList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    // Format for displaying and parsing dates
    private static DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public static void main(String[] args) {
        System.out.println("--- Pet Care Scheduler Initialized ---");
        
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Register New Pet");
            System.out.println("2. Schedule Appointment");
            System.out.println("3. Display Records (Sub-menu)");
            System.out.println("4. Generate Reports");
            System.out.println("5. Store Data & Exit");
            System.out.print("Select an option: ");

            try {
                String input = scanner.nextLine();
                int choice = Integer.parseInt(input);

                switch (choice) {
                    case 1:
                        registerPet();
                        break;
                    case 2:
                        scheduleAppointment();
                        break;
                    case 3:
                        displayRecords();
                        break;
                    case 4:
                        generateReport();
                        break;
                    case 5:
                        storeData();
                        isRunning = false;
                        System.out.println("Data stored. Shutting down. Happy Coding!");
                        break;
                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // --- 1. REGISTER PET ---
    public static void registerPet() {
        System.out.println("\n--- Registering New Pet ---");
        Pet newPet = new Pet();

        System.out.print("Enter Unique Pet ID: ");
        String id = scanner.nextLine();
        
        // Basic check to see if ID already exists
        if (findPetById(id) != null) {
            System.out.println("Error: Pet ID already exists. Try again.");
            return;
        }
        newPet.setPetId(id);

        System.out.print("Enter Pet Name: ");
        newPet.setName(scanner.nextLine());

        System.out.print("Enter Species/Breed: ");
        newPet.setSpecies(scanner.nextLine());

        try {
            System.out.print("Enter Age: ");
            newPet.setAge(Integer.parseInt(scanner.nextLine()));
        } catch (NumberFormatException e) {
            System.out.println("Invalid age. Defaulting to 0.");
            newPet.setAge(0);
        }

        System.out.print("Enter Owner Name: ");
        newPet.setOwnerName(scanner.nextLine());

        System.out.print("Enter Contact Number: ");
        newPet.setContactNumber(scanner.nextLine());

        petList.add(newPet);
        System.out.println("Success: " + newPet.getName() + " added to system.");
    }

    // --- 2. SCHEDULE APPOINTMENT (With Validations) ---
    public static void scheduleAppointment() {
        System.out.println("\n--- Schedule Appointment ---");

        // Validation 1: Check if pet exists
        System.out.print("Enter Pet ID: ");
        String petId = scanner.nextLine();
        Pet pet = findPetById(petId);

        if (pet == null) {
            System.out.println("Error: Pet ID not found.");
            return;
        }

        // Validation 2: Validate Appointment Type
        // We allow: Vet, Grooming, Vaccination
        List<String> validTypes = Arrays.asList("vet", "grooming", "vaccination");
        String type = "";
        boolean typeValid = false;
        
        while (!typeValid) {
            System.out.print("Enter Type (Vet, Grooming, Vaccination): ");
            type = scanner.nextLine();
            if (validTypes.contains(type.toLowerCase())) {
                typeValid = true;
            } else {
                System.out.println("Invalid type. Please choose Vet, Grooming, or Vaccination.");
            }
        }

        // Validation 3: Future Date Validation
        LocalDateTime appointmentDateTime = null;
        boolean dateValid = false;

        while (!dateValid) {
            System.out.print("Enter Date & Time (yyyy-MM-dd HH:mm): ");
            String dateStr = scanner.nextLine();
            try {
                appointmentDateTime = LocalDateTime.parse(dateStr, formatter);
                
                if (appointmentDateTime.isAfter(LocalDateTime.now())) {
                    dateValid = true;
                } else {
                    System.out.println("Error: Appointment must be in the future.");
                }
            } catch (DateTimeParseException e) {
                System.out.println("Format Error. Please use 'yyyy-MM-dd HH:mm' (e.g., 2025-12-25 14:30)");
            }
        }

        System.out.print("Enter Notes (optional): ");
        String notes = scanner.nextLine();

        Appointment newAppt = new Appointment(type, appointmentDateTime, notes);
        pet.addAppointment(newAppt);
        System.out.println("Appointment confirmed for " + pet.getName());
    }

    // --- 3. DISPLAY RECORDS ---
    public static void displayRecords() {
        System.out.println("\n--- Display Menu ---");
        System.out.println("a. All registered pets");
        System.out.println("b. All appointments for a specific pet");
        System.out.println("c. Upcoming appointments (All pets)");
        System.out.println("d. Past appointment history (All pets)");
        System.out.print("Select option: ");
        String choice = scanner.nextLine().toLowerCase();

        LocalDateTime now = LocalDateTime.now();

        switch (choice) {
            case "a":
                for (Pet p : petList) {
                    System.out.println(p.getPetId() + ": " + p.getName() + " (" + p.getSpecies() + ")");
                }
                break;

            case "b":
                System.out.print("Enter Pet ID: ");
                Pet p = findPetById(scanner.nextLine());
                if (p != null) {
                    System.out.println("Appointments for " + p.getName() + ":");
                    for (Appointment a : p.getAppointments()) {
                        System.out.println(" - " + a.getAppointmentDateTime().format(formatter) + " (" + a.getAppointmentType() + ")");
                    }
                } else {
                    System.out.println("Pet not found.");
                }
                break;

            case "c": // Upcoming
                System.out.println("--- Upcoming Appointments ---");
                for (Pet pet : petList) {
                    for (Appointment a : pet.getAppointments()) {
                        if (a.getAppointmentDateTime().isAfter(now)) {
                            System.out.println(pet.getName() + ": " + a.toString());
                        }
                    }
                }
                break;

            case "d": // Past
                System.out.println("--- Past History ---");
                for (Pet pet : petList) {
                    for (Appointment a : pet.getAppointments()) {
                        if (a.getAppointmentDateTime().isBefore(now)) {
                            System.out.println(pet.getName() + ": " + a.toString());
                        }
                    }
                }
                break;
            default:
                System.out.println("Invalid selection.");
        }
    }

    // --- 4. GENERATE REPORT ---
    public static void generateReport() {
        System.out.println("\n--- Reports ---");
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime nextWeek = now.plusWeeks(1);
        LocalDateTime sixMonthsAgo = now.minusMonths(6);

        // Report 1: Appointments in next week
        System.out.println("\n[1] Appointments in the next 7 days:");
        boolean foundNextWeek = false;
        for (Pet p : petList) {
            for (Appointment a : p.getAppointments()) {
                LocalDateTime aptTime = a.getAppointmentDateTime();
                if (aptTime.isAfter(now) && aptTime.isBefore(nextWeek)) {
                    System.out.println(" - " + p.getName() + " has " + a.getAppointmentType() + " on " + aptTime.format(formatter));
                    foundNextWeek = true;
                }
            }
        }
        if (!foundNextWeek) System.out.println("None found.");

        // Report 2: Overdue for Vet Visit (> 6 months)
        System.out.println("\n[2] Pets overdue for Vet visit (> 6 months or never):");
        for (Pet p : petList) {
            boolean hasRecentVet = false;
            boolean hasAnyVet = false;

            for (Appointment a : p.getAppointments()) {
                // Check if it is a VET appointment
                if (a.getAppointmentType().equalsIgnoreCase("Vet")) {
                    hasAnyVet = true;
                    if (a.getAppointmentDateTime().isAfter(sixMonthsAgo)) {
                        hasRecentVet = true;
                    }
                }
            }

            if (!hasRecentVet) {
                String status = hasAnyVet ? "Last visit > 6 months ago" : "Never visited";
                System.out.println(" - " + p.getName() + " (Owner: " + p.getOwnerName() + ") -> " + status);
            }
        }
    }

    // --- 5. STORE DATA ---
    public static void storeData() {
        // Writing to a simple text file format: CSV-style
        // Format: ID,Name,Owner,ApptCount
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("pet_data.txt"))) {
            for (Pet p : petList) {
                writer.write("PET," + p.getPetId() + "," + p.getName() + "," + p.getOwnerName());
                writer.newLine();
                
                // Write appointments under the pet
                for (Appointment a : p.getAppointments()) {
                    writer.write("APPT," + a.getAppointmentType() + "," + a.getAppointmentDateTime().toString() + "," + a.getNotes());
                    writer.newLine();
                }
            }
            System.out.println("File 'pet_data.txt' written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // --- HELPER METHOD ---
    private static Pet findPetById(String id) {
        for (Pet p : petList) {
            if (p.getPetId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
}