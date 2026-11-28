
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Count frequency of each factor
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 2: Calculate how many free items each factor unlocks
        int[] gain = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            int total = 0;

            for (int j = i; j <= n; j += i) {
                total += freq[j];
            }

            gain[i] = total - 1;
        }

        // Step 3: Sort items by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        int minPrice = items[0][1];

        long remaining = budget;
        long answer = 0;

        // Step 4: Buy items that provide an additional free item
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            // No benefit compared with buying cheapest items
            if (price >= 2L * minPrice) {
                break;
            }

            // Maximum bonus purchases possible
            long count = Math.min(
                gain[factor],
                remaining / price
            );

            answer += 2 * count;
            remaining -= count * price;
        }

        // Step 5: Spend remaining budget on cheapest item
        answer += remaining / minPrice;

        return (int) answer;
    }
}
