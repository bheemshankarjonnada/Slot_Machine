import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        int bet;
        int balance = 100;
        int payout;
        String PlayAgain;
        String[] row;

        System.out.println("########################");
        System.out.println("WELCOME TO SLOT MACHINE ");
        System.out.println("⚽ 🏈 🏀 🏐");
        System.out.println("########################");
        System.out.println("Your Balance is " + balance);
        while (balance > 0) {
            System.out.print("Enter Your bet amount To Play Game : ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if (bet > balance) {
                System.out.println("Insufficient amount");
                continue;

            } else if (bet <= 0) {
                System.out.println("You much add more than 0 amount");
            }
            if (bet > 0) {
                System.out.println("Valid Amount");
                balance -= bet;
                System.out.println(balance);
            }
            System.out.println("SPINNING......");
            row = SpinRow();
            PrintRow(row);
            payout = Payout(row, bet);

            if (payout > 0) {
                System.out.println("you won the game : " + payout);
                balance += payout;
            } else {
                System.out.println("SORRY YOU LOST THIS ROUND ! ");
            }
            System.out.print("do you want to play again (Y/N) : ");
            PlayAgain = scanner.nextLine().toUpperCase();

            if(!PlayAgain.equals("Y")){
                System.out.println("Thanks For Playing");
                break;
            }

        }
        System.out.println("Your total balance is " + balance);
        scanner.close();
    }

    static String[] SpinRow() {
        String[] symbol = {"🏈", "⚽", "🏀", "🏐"};
        String[] row = new String[3];
        Random random = new Random();
        for (int i = 0; i < 3; i++)
            row[i] = symbol[random.nextInt(symbol.length)];
        System.out.println(row[0] + row[1] + row[2]);
        return row;
    }

    static void PrintRow(String[] row){
        System.out.println("###############");
        System.out.println(" "+ String.join(" | ", row) );
        System.out.println("###############");

    }

    static int Payout(String[] row, int bet) {
        if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🏈" -> bet * 2;
                case "⚽" -> bet * 3;
                case "🏀" -> bet * 4;
                case "🏐" -> bet * 10;
                default -> 0;
            };
        }
            else if (row[1].equals(row[2])){
                return switch (row[1]) {
                    case "🏈" -> bet * 2;
                    case "⚽" -> bet * 3;
                    case "🏀" -> bet * 4;
                    case "🏐" -> bet * 10;
                    default -> 0;
                };

            }
        return 0;
    }
}