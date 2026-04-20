import java.util.Random;
import java.util.Scanner;

public class SlotMachine {
    public static void main(String[] args) {

        // declare variables
        Scanner scanner = new Scanner(System.in);
        int balance;
        int bet;
        int payout;
        String[] row;
        String playAgain;
        // display welcome message
        System.out.println("**************************");
        System.out.println("Welcome to the slot machine!");
        System.out.println("These are your Symbols: 🍭 🧁 🍫 🍩 🍪");
        System.out.println("**************************");

        while (true) {
            System.out.print ("Enter your balance (min R100) :");
            balance = scanner.nextInt();
            scanner.nextLine();

            if (balance >= 100) {
                break;
            } else {
                System.out.println("insufficient funds. Amount must be R100 or more!");
            }
        }


        // verify balance > 0
        while (balance > 0) {
            System.out.println("Available balance: R" + balance);
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            // verify if bet > balance
            if (bet > balance) {

                System.out.println("INSUFFICIENT FUNDS");
                continue;
                // verify if bet > 0
            } else if (bet <= 0) {

                System.out.println("Bet must be greater than 0");
                continue;
                // subtract bet from balance
            } else {
                balance -= bet;
                System.out.println("R" + balance);
            }
            System.out.println("Spinning...");
            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);

            if (payout > 0) {
                System.out.println("You win R" + payout);
                balance += payout;
            } else {
                System.out.println("Sorry you lost this round");
            }

            // ask to play again
            System.out.println("Play Again : ");
            playAgain = scanner.nextLine().toUpperCase();

            if (!playAgain.equals("Y")) {
                break;
            }


        }

        // display exit message


        scanner.close();
    }

    // spin row
    static String[] spinRow() {


        String[] symbols = {"🍭", "🧁", "🍫", "🍩", "🍪"};
        String[] row = new String[3];
        Random random = new Random();


        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];

        }


        return row;
    }

    // print row
    static void printRow(String[] row) {

        System.out.println("***********");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("***********");

    }

    // get payout
    static int getPayout(String[] row, int bet) {

        if (row[0].equals(row[1]) && row[1].equals(row[2])) {

            return switch (row[0]) {
                case "🍭" -> bet * 3;
                case "🧁", "🍫" -> bet * 6;
                case "🍩" -> bet * 10;
                case " 🍪" -> bet * 20;
                default -> 0;
            };

        } else if (row[0].equals(row[1])) {

            return switch (row[0]) {
                case "🍭" -> bet * 2;
                case "🧁", "🍫" -> bet * 3;
                case "🍩" -> bet * 5;
                case " 🍪" -> bet * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])) {

            return switch (row[1]) {
                case "🍭" -> bet * 2;
                case "🧁", "🍫" -> bet * 3;
                case "🍩" -> bet * 5;
                case " 🍪" -> bet * 10;
                default -> 0;
            };
        }


            return 0;
        }
    }



