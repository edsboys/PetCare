🐾 PetCare Scheduler
A robust, console-based Java application designed to manage veterinary records, patient history, and appointment scheduling. This project demonstrates core Object-Oriented Programming (OOP) principles, specifically focusing on object composition, input validation, and temporal logic using the Java Time API.

⚡ Key Features
Smart Registration: Register pets with unique IDs and validate age inputs.

Appointment Logic:

Composition: Implements a "Has-A" relationship where Pet objects maintain their own list of Appointment objects.

Validation: Prevents scheduling appointments in the past and restricts appointment types to valid categories (Vet, Grooming, Vaccination).

Reporting Engine:

Generate lists of upcoming appointments for the next 7 days.

Identify "At-Risk" pets who haven't had a Vet visit in over 6 months.

Data Persistence: Exports the current state of pets and appointments to a structured text file (pet_data.txt) for external storage.

Robust Error Handling: graceful handling of NumberFormatException and DateTimeParseException to prevent crashes during user input.

🛠️ Tech Stack
Language: Java (JDK 8+)

Key Libraries:

java.time (LocalDateTime, DateTimeFormatter) for precision scheduling.

java.util (ArrayList, Scanner) for data structures and input.

java.io (BufferedWriter) for file output.

📂 Project Structure
```bash
PetCareScheduler/
├── Appointment.java       # POJO class defining appointment attributes (Date, Type, Notes)
├── Pet.java               # POJO class defining Pet attributes and containing List<Appointment>
├── PetCareScheduler.java  # Main entry point. Contains the UI loop, business logic, and file I/O
└── README.md              # Project documentation
```

🚀 How to Run
Compile the source code: Open your terminal/command prompt in the project directory and run:

```bash
javac *.java
```

Run the application:

```bash
java PetCareScheduler
```

📖 Usage Guide
Upon running the application, you will be presented with a Main Menu:

Register New Pet: Input details like ID, Name, Breed, and Owner info.

Schedule Appointment: Link an appointment to an existing Pet ID.

Note: Date format must be yyyy-MM-dd HH:mm (e.g., 2025-12-25 14:00).

Display Records: View all pets, specific pet history, or filter by Past/Upcoming dates.

Generate Reports: Check who is coming in next week or who is overdue for a checkup.

Store Data & Exit: Saves all session data to pet_data.txt and closes the app.

🧠 Logic Highlights
The "Overdue" Algorithm
The system uses a smart check to determine if a pet is neglected:

```java
// Logic inside PetCareScheduler.java
if (appointmentType == "Vet" && appointmentDate > 6_months_ago) {
    status = "Up to Date";
} else {
    status = "Overdue";
}
```

Data Composition
Instead of managing two disconnected lists, the system uses proper OOP composition: Pet ➡️ contains list of ➡️ Appointment objects.

🔮 Future Improvements
Implement loadData() to parse the text file back into memory upon startup.

Add a GUI using JavaFX.

Integrate a SQLite database for persistent storage.

👨‍💻 Author
Developed by Mpho Matseka as a final-year software development project. Specializing in Java, Backend Logic, and Clean Code practices.