import java.util.Scanner;
import java.util.Random;

public class FortuneCookie {

    enum FortuneCategory {
        LOVE, CAREER, HEALTH, WISDOM, FUNNY, GENERAL
    }

    static class Fortune {
        String message;
        FortuneCategory category;

        Fortune(String message, FortuneCategory category) {
            this.message = message;
            this.category = category;
        }

        @Override
        public String toString() {
           return "[" + category + "]" + message; 
        }
    }

    private static final Fortune[] ALL_FORTUNES = {
        new Fortune("Your kindness will lead you to unexpected places.", FortuneCategory.WISDOM),
        new Fortune("Today is a good day to try something new.", FortuneCategory.GENERAL),
        new Fortune("Muddy water is best cleared by leaving it alone.", FortuneCategory.WISDOM),
        new Fortune("Don't pay for Netflix that you can't use.", FortuneCategory.FUNNY),
        new Fortune("True love takes time to blossom.", FortuneCategory.LOVE),
        new Fortune("A promotion opportunity awaits you.", FortuneCategory.CAREER),
        new Fortune("Remember to drink water and rest.", FortuneCategory.HEALTH),
        new Fortune("Networking will pay off this week.", FortuneCategory.CAREER)
    };

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        // Welcome message
        System.out.println("🥠 Welcome to the Fortune Cookie Generator!");
        System.out.println("Press ENTER to crack open your cookie (or type 'exit' to quit).");
        // Main Loop
        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            // Exit condition
            if (input.equalsIgnoreCase("exit")) {
                break;
            }

            // Generate and display a random fortune
            int index = rand.nextInt(ALL_FORTUNES.length);
            System.out.println("Your fortune: " + ALL_FORTUNES[index].message);
            System.out.println();
        }

        // Farewell message
        System.out.println("Goodbye, wise soul.");
        scanner.close();
    }
}
    

