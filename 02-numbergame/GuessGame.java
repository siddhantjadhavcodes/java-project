import java.util.HashMap;
import java.util.Random;

public class GuessGame {
    private static final HashMap<Difficulty, Integer> bestScores = new HashMap<>();
    private final Difficulty difficulty;
    private final int secretNumber;
    private int attemptsUsed;
    private boolean won;

    public GuessGame(Difficulty difficulty) {
        this.difficulty = difficulty;
        Random random = new Random();
        this.secretNumber = random.nextInt(difficulty.getMax() - difficulty.getMin() + 1) + difficulty.getMin();
    }

    public int guess(int number) {
        if (isOver()) {
            throw new IllegalStateException("The Game Is Already Over");
        }
        if (number < difficulty.getMin() || number > difficulty.getMax()) {
            throw new IllegalArgumentException(
                    "Enter a number from " + difficulty.getMin() + " to " + difficulty.getMax());

        }
        attemptsUsed++;
        if (number == secretNumber) {
            won = true;
        }
        return Integer.compare(number, secretNumber);
    }

    public int getAttemptsUsed() {
        return attemptsUsed;
    }

    public boolean isWon() {
        return won;
    }

    public boolean isOver() {
        return won || attemptsUsed >= difficulty.getMaxTries();
    }

    public int getSecretNumber() {
        return secretNumber;
    }

    public void recordBestScore() {
        if (!won) {
            throw new IllegalStateException("Only A Won Game Can Set A Best Score");
        }
        Integer best = bestScores.get(difficulty);
        if (best == null || attemptsUsed < best) {
            bestScores.put(difficulty, attemptsUsed);
        }
    }

    public static Integer getBestScore(Difficulty difficulty) {
        return bestScores.get(difficulty);
    }

}
