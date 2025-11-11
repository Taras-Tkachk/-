import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReservationBot {
    private final List<Reservation> reservations = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public String processMessage(String msg) {
        if (msg == null) return "Error: empty message.";
        msg = msg.toLowerCase().trim();

        if (msg.contains("menu")) {
            return """
                    Available commands:
                    • 'book' - create a new reservation
                    • 'list' - show all reservations
                    • 'exit' - quit the bot
                    """;
        }

        if (msg.contains("book")) {
            return makeReservation();
        }

        if (msg.contains("list")) {
            if (reservations.isEmpty()) return "No active reservations.";
            StringBuilder sb = new StringBuilder("Your reservations:\n");
            for (Reservation r : reservations) {
                sb.append("- ").append(r.toString()).append("\n");
            }
            return sb.toString();
        }

        if (msg.contains("exit") || msg.equals("quit")) {
            return "Thanks for using the reservation bot.";
        }

        return "I did not understand that. Type 'menu' to see available commands.";
    }

    private String makeReservation() {
        try {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) return "Name cannot be empty.";

            System.out.print("Number of people: ");
            String peopleRaw = scanner.nextLine().trim();
            int peopleCount;
            try {
                peopleCount = Integer.parseInt(peopleRaw);
                if (peopleCount <= 0) return "Number of people must be positive.";
            } catch (NumberFormatException e) {
                return "Invalid number format.";
            }

            System.out.print("Enter date (yyyy-mm-dd): ");
            String dateRaw = scanner.nextLine().trim();
            LocalDate date;
            try {
                date = LocalDate.parse(dateRaw);
            } catch (Exception e) {
                return "Invalid date format. Example: 2025-07-15";
            }

            System.out.print("Enter time (HH:mm, 24-hour format): ");
            String timeRaw = scanner.nextLine().trim();
            LocalTime time;
            try {
                time = LocalTime.parse(timeRaw);
            } catch (Exception e) {
                return "Invalid time format. Example: 19:30";
            }

            Reservation reservation = new Reservation(name, peopleCount, date, time);
            reservations.add(reservation);

            return "Reservation created successfully:\n" + reservation.toString();
        } catch (Exception ex) {
            return "An error occurred: " + ex.getMessage();
        }
    }
}