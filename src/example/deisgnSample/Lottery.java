package example.deisgnSample;

public class Lottery {
    /*
        An exciting new lottery game is being launched. The game is simple to play! Players guess six numbers ranging
        from 1 to 60 (inclusive).Winnings are calculated as follows:

        Criteria-1:
        If the player guessed fewer than three correct numbers for the draw, they will win the sum of the numbers drawn.
        Example:
        player numbers: 1, 2, 3, 4, 5, 6
        winning numbers: 7, 8, 9, 10, 11, 12
        prize: £57

        Criteria-2:
        If the player guessed three to five numbers correctly, they will win £100 for sum of  number they guessed, plus the multiplication of every number which they missed.
        Example:
        player numbers: 1, 2, 3, 4, 5, 6
        winning numbers: 3, 4, 5, 6, 7, 8
        prize: £1,856

        Criteria-3:
        If the player guessed all six numbers correctly, they will win £10,000 multiplied by the sum of every number drawn!
        Example:
        player numbers: 1, 2, 3, 4, 5, 6
        winning numbers: 1, 2, 3, 4, 5, 6
        prize: £210,000
     */
    private static final int WINNING_THRESHOLD_1 = 3;
    private static final int WINNING_THRESHOLD_2 = 6;
    private static final int PRIZE_2 = 100;
    private static final int PRIZE_3 = 10_000;
    private static final int DRAW_SIZE = 6;


    public int calculatePrize(int[] playerNumbers, int[] winningNumbers) {
        int correctNumbers = 0;
        int sumOfNumbers = 0;
        int sumOfMissedNumbers = 1;
        for (int i = 0; i < DRAW_SIZE; i++) {
            if (playerNumbers[i] == winningNumbers[i]) {
                correctNumbers++;
            } else {
                sumOfMissedNumbers *= winningNumbers[i];
            }
            sumOfNumbers += winningNumbers[i];
        }
        if (correctNumbers < WINNING_THRESHOLD_1) {
            return sumOfNumbers;
        } else if (correctNumbers >= WINNING_THRESHOLD_1 && correctNumbers < WINNING_THRESHOLD_2) {
            return PRIZE_2 + sumOfMissedNumbers;
        } else if (correctNumbers == WINNING_THRESHOLD_2) {
            return PRIZE_3 * sumOfNumbers;
        }
        return 0;
    }

    public static void main(String[] args) {
        Lottery lottery = new Lottery();
        int[] playerNumbers = {1, 2, 3, 4, 5, 6};
        int[] winningNumbers = {1, 2, 3, 4, 5, 6};
        int prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);
        // Test with other scenarios
        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{7, 8, 9, 10, 11, 12};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);

        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{3, 4, 5, 6, 7, 8};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);

        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 6};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);
        // Test with edge cases
        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 60};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);

        playerNumbers = new int[]{1, 2, 3, 4, 5, 60};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 6};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);
        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 6};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);
        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 6};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);
        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 6};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);
        playerNumbers = new int[]{1, 2, 3, 4, 5, 6};
        winningNumbers = new int[]{1, 2, 3, 4, 5, 6};
        prize = lottery.calculatePrize(playerNumbers, winningNumbers);
        System.out.println("Prize: ��" + prize);


    }

}
