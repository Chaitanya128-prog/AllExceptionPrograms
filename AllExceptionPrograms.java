public class AllExceptionPrograms {

    // 1. ATM Withdrawal System
    public static void atmSystem() {
        int balance = 10000;
        int withdrawAmount = 12000;
        try {
            if (withdrawAmount > balance)
                throw new Exception("Insufficient funds! Your balance is ₹" + balance);
            else {
                balance -= withdrawAmount;
                System.out.println("Withdrawal successful! Remaining balance: ₹" + balance);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 2. Student Grade Parser
    public static void gradeParser() {
        String[] grades = {"90", "A+", "85"};
        for (String grade : grades) {
            try {
                int score = Integer.parseInt(grade);
                System.out.println("Valid grade: " + score);
            } catch (Exception e) {
                System.out.println("Invalid grade input: " + grade);
            }
        }
    }

    // 3. Login System
    public static void loginSystem() {
        String username = "admin";
        String password = "1234";

        String inputUser = "user";
        String inputPass = "123";

        try {
            if (!inputUser.equals(username) || !inputPass.equals(password))
                throw new Exception("Invalid username or password!");
            System.out.println("Login successful!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 4. Online Order Processing
    public static void orderProcessing() {
        int randomOutcome = (int) (Math.random() * 3);
        try {
            if (randomOutcome == 0)
                throw new Exception("Product is out of stock!");
            else if (randomOutcome == 1)
                throw new Exception("Payment processing failed!");
            else
                System.out.println("Order placed successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 5. Banking Transaction System
    public static void bankingTransaction() {
        int randomIssue = (int) (Math.random() * 3);
        try {
            if (randomIssue == 0)
                throw new Exception("Transaction failed: Negative amount entered.");
            else if (randomIssue == 1)
                throw new Exception("Transaction failed: Insufficient balance.");
            else
                throw new Exception("Transaction failed: Network error occurred.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 6. Vehicle Maintenance Tracker
    public static void vehicleMaintenance() {
        java.time.LocalDate serviceDate = java.time.LocalDate.of(2024, 1, 1);
        int mileage = 15000;
        try {
            if (mileage < 0)
                throw new Exception("Invalid mileage entered!");
            if (serviceDate.isBefore(java.time.LocalDate.now()))
                throw new Exception("Service is overdue!");
            System.out.println("Vehicle maintenance is up to date.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 7. Library Management System
    public static void librarySystem() {
        java.util.Map<String, Boolean> books = new java.util.HashMap<>();
        books.put("Java101", true);
        books.put("PythonBasics", true);
        books.put("CPlusPlus", false);

        String bookToBorrow = "CPlusPlus";
        java.util.List<String> borrowed = new java.util.ArrayList<>();
        try {
            if (borrowed.size() >= 5)
                throw new Exception("User has already borrowed 5 books.");
            if (!books.getOrDefault(bookToBorrow, false))
                throw new Exception("Book not available.");
            borrowed.add(bookToBorrow);
            books.put(bookToBorrow, false);
            System.out.println("Borrowed successfully: " + bookToBorrow);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 8. Temperature Conversion Tool
    public static void temperatureTool() {
        double temp = -500;
        char unit = 'F';
        try {
            if ((unit == 'C' && temp < -273.15) || (unit == 'F' && temp < -459.67))
                throw new Exception("Error: Temperature below absolute zero is not possible!");
            double converted = (unit == 'C') ? (temp * 9 / 5) + 32 : (temp - 32) * 5 / 9;
            System.out.println("Converted temperature: " + converted);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 9. Online Exam Submission
    public static void examSubmission() {
        java.time.LocalDateTime deadline = java.time.LocalDateTime.of(2025, 11, 5, 23, 59);
        String fileName = "exam.docx";
        java.time.LocalDateTime submissionTime = java.time.LocalDateTime.now();
        try {
            if (!fileName.endsWith(".pdf"))
                throw new Exception("Submission failed: invalid file format.");
            if (submissionTime.isAfter(deadline))
                throw new Exception("Submission failed: exam submitted late.");
            System.out.println("Submission successful!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // 10. Movie Ticket Booking
    public static void movieBooking() {
        java.util.Map<Integer, Boolean> seats = new java.util.HashMap<>();
        for (int i = 1; i <= 5; i++) seats.put(i, true);

        int seatToBook = 2;
        try {
            if (!seats.containsKey(seatToBook))
                throw new Exception("Seat number doesn't exist.");
            if (!seats.get(seatToBook))
                throw new Exception("Seat already booked.");
            seats.put(seatToBook, false);
            System.out.println("Seat " + seatToBook + " booked successfully!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    // Main method to call all programs
    public static void main(String[] args) {
        System.out.println("1️⃣ ATM Withdrawal System:");
        atmSystem();

        System.out.println("\n2️⃣ Student Grade Parser:");
        gradeParser();

        System.out.println("\n3️⃣ Login System:");
        loginSystem();

        System.out.println("\n4️⃣ Online Order Processing:");
        orderProcessing();

        System.out.println("\n5️⃣ Banking Transaction System:");
        bankingTransaction();

        System.out.println("\n6️⃣ Vehicle Maintenance Tracker:");
        vehicleMaintenance();

        System.out.println("\n7️⃣ Library Management System:");
        librarySystem();

        System.out.println("\n8️⃣ Temperature Conversion Tool:");
        temperatureTool();

        System.out.println("\n9️⃣ Online Exam Submission:");
        examSubmission();

        System.out.println("\n🔟 Movie Ticket Booking:");
        movieBooking();
    }
}
