import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ReservationBot bot = new ReservationBot();

        System.out.println("Hello! I can help you book a restaurant table or view your reservations.");
        System.out.println("Type 'menu' to see available commands.");

        while (true) {
            System.out.print("\nYou: ");
            String input = scanner.nextLine().trim();

            String response = bot.processMessage(input);
            System.out.println("Bot: " + response);

            if (input.equalsIgnoreCase("exit")) {
                break;
            }
        }

        System.out.println("Goodbye!");
    }
}