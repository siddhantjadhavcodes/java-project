import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean playAgain = true;

        while (playAgain) {
            Difficulty chosen = null;

            while (chosen == null) {
                System.out.println("Choose a difficulty");
                for (Difficulty difficulty : Difficulty.values()) {
                    System.out.println((difficulty.ordinal() + 1) + ". " + difficulty + " (" + difficulty.getMin() + "-"
                            + difficulty.getMax() + "," + difficulty.getMaxTries() + " tries)");
                }
                System.out.println("0. Exit");

                String choice = sc.nextLine().trim();

                if (choice.equals("1")) {
                    chosen = Difficulty.EASY;

                } else if (choice.equals("2")) {
                    chosen = Difficulty.MEDIUM;
                } else if (choice.equals("3")) {
                    chosen = Difficulty.HARD;
                } else if (choice.equals("0")) {
                    break;
                } else {
                    System.out.println("Please Enter 1, 2 or 3");
                }
            }

            if (chosen == null) {
                break;
            }
            System.out.println("You Chose " + chosen);
            GuessGame game = new GuessGame(chosen);

            while (!game.isOver()) {
                System.out.println("Enter Your Guess : ");
                int result;
                try {
                    int number = Integer.parseInt(sc.nextLine().trim());
                    result = game.guess(number);
                } catch (NumberFormatException e) {
                    System.out.println("Please Enter A Whole Number");
                    continue;
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                    continue;
                }

                if (result > 0) {
                    System.out.println("Too High");
                } else if (result < 0) {
                    System.out.println("Too Low");
                }

                System.out.println("Attempts Used : " + game.getAttemptsUsed() + "/" + chosen.getMaxTries());

            }

            if (game.isWon()) {
                System.out.println("Correct! You Won.");
                game.recordBestScore();
            } else {
                System.out.println("You Lost. The Number Was " + game.getSecretNumber());
            }

            Integer best = GuessGame.getBestScore(chosen);
            if (best == null) {
                System.out.println("Best score For " + chosen + " : None Yet");
            } else {
                System.out.println("Best Score For " + chosen + " : " + best + "Attempts");
            }

            String answer = "";
            while (!answer.equals("y") && !answer.equals("n")) {
                System.out.println("Play Again? (y/n)");
                answer = sc.nextLine().trim().toLowerCase();
                if (!answer.equals("y") && !answer.equals("n")) {
                    System.out.println("Please Enter y or n");
                }
            }
            playAgain = answer.equals("y");
        }
        System.out.println("Thanks For PLaying");
        sc.close();
    }
}
