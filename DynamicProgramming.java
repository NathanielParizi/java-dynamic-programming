import java.util.Arrays;

public class DynamicProgramming {
    static long houseRobber(int[] values) {
        long[] memo = new long[values.length];
        Arrays.fill(memo, -1);
        return bestThrough(values, values.length - 1, memo);
    }

    private static long bestThrough(int[] values, int i, long[] memo) {
        if (i < 0) return 0;
        if (memo[i] == -1) {
            long skip = bestThrough(values, i - 1, memo);
            long take = values[i] + bestThrough(values, i - 2, memo);
            memo[i] = Math.max(skip, take);
        }
        return memo[i];
    }

    static int minimumCoins(int[] coins, int amount) {
        if (amount < 0) throw new IllegalArgumentException("Amount must be nonnegative");
        for (int coin : coins) {
            if (coin <= 0) throw new IllegalArgumentException("Coins must be positive");
        }
        int[] best = new int[amount + 1];
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int sum = 1; sum <= amount; sum++) {
            for (int coin : coins) {
                if (coin > sum || best[sum - coin] == -1) continue;
                int count = best[sum - coin] + 1;
                if (best[sum] == -1 || count < best[sum]) best[sum] = count;
            }
        }
        return best[amount];
    }

    static int lcsLength(String a, String b) {
        if (a.isEmpty() || b.isEmpty()) return 0;
        if (a.length() < b.length()) return lcsLength(b, a);
        int[] previous = new int[b.length() + 1];
        int[] current = new int[b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    current[j] = previous[j - 1] + 1;
                } else {
                    current[j] = Math.max(previous[j], current[j - 1]);
                }
            }
            int[] temp = previous;
            previous = current;
            current = temp;
        }
        return previous[b.length()];
    }

    public static void main(String[] args) {
        System.out.println(houseRobber(new int[] {2, 7, 9, 3, 1}));
        System.out.println(minimumCoins(new int[] {1, 3, 4}, 6));
        System.out.println(lcsLength("abcde", "ace"));
    }
}
