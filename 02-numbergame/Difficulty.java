public enum Difficulty {
    EASY(1, 50, 10),
    MEDIUM(1, 100, 7),
    HARD(1, 500, 9);

    private final int min;
    private final int max;
    private final int maxTries;

    Difficulty(int min, int max, int maxTries) {
        this.min = min;
        this.max = max;
        this.maxTries = maxTries;
    }

    public int getMin() {
        return min;
    }

    public int getMax() {
        return max;
    }

    public int getMaxTries() {
        return maxTries;
    }
}
