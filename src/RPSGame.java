import java.util.Scanner;
public class RPSGame {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String playerAMove;

        String playerBMove;

        String playAgain;

        boolean loopResponse = true;

        boolean loopGame = false;

        System.out.println("Welcome to Rock Paper Scissors!");

        do {

            do {

                System.out.println("Player A, please enter your move [R/P/S]:");

                playerAMove = in.nextLine();

                if (playerAMove.equalsIgnoreCase("R") || playerAMove.equalsIgnoreCase("P") || playerAMove.equalsIgnoreCase("S")) {

                    loopResponse = false;

                }
                else {

                    System.out.println("Error: Invalid input received...");

                }
            } while (loopResponse == true);

            loopResponse = true;

            do {

                System.out.println("Player B, please enter your move [R/P/S]:");

                playerBMove = in.nextLine();

                if (playerBMove.equalsIgnoreCase("R") || playerBMove.equalsIgnoreCase("P") || playerBMove.equalsIgnoreCase("S")) {

                    loopResponse = false;

                }
                else {

                    System.out.println("Error: Invalid input received...");

                }
            } while (loopResponse == true);

            loopResponse = true;

            if (playerAMove.equalsIgnoreCase("R") && playerBMove.equalsIgnoreCase("R")){

                System.out.println("Rock ties against Rock, it's a tie!");

            }
            else if (playerAMove.equalsIgnoreCase("P") && playerBMove.equalsIgnoreCase("P")) {

                System.out.println("Paper ties against Paper, it's a tie!");

            }
            else if (playerAMove.equalsIgnoreCase("S") && playerBMove.equalsIgnoreCase("S")) {

                System.out.println("Scissors ties against Scissors, it's a tie!");

            }
            else if (playerAMove.equalsIgnoreCase("R") && playerBMove.equalsIgnoreCase("P")) {

                System.out.println("Rock is covered by Paper, player B wins!");

            }
            else if (playerAMove.equalsIgnoreCase("P") && playerBMove.equalsIgnoreCase("S")) {

                System.out.println("Paper is cut by Scissors, player B wins!");

            }
            else if (playerAMove.equalsIgnoreCase("S") && playerBMove.equalsIgnoreCase("R")) {

                System.out.println("Scissors is crushed by Rock, player B wins!");

            }
            else if (playerAMove.equalsIgnoreCase("R") && playerBMove.equalsIgnoreCase("S")) {

                System.out.println("Rock crushes Scissors, player A wins!");

            }
            else if (playerAMove.equalsIgnoreCase("P") && playerBMove.equalsIgnoreCase("R")) {

                System.out.println("Paper covers Rock, player A wins!");

            }
            else {

                System.out.println("Scissors cuts Paper, player A wins!");

            }

            do {

                System.out.println("Would you like to play again [Y/N]:");

                playAgain = in.nextLine();

                if (playAgain.equalsIgnoreCase("Y")) {

                    loopResponse = false;

                    loopGame = true;

                }
                else if (playAgain.equalsIgnoreCase("N")) {

                    loopResponse = false;

                    loopGame = false;

                }
                else {

                    System.out.println("Error: Invalid input received...");

                }
            } while (loopResponse == true);
        } while (loopGame == true);
    }
}
