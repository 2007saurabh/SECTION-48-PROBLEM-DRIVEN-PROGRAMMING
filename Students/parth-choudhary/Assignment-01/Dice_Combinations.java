import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Dice_Combinations {
	private static final int MOD = 1_000_000_007;

	public static void main(String[] args) throws Exception {
		BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
		int n = Integer.parseInt(reader.readLine().trim());

		int[] ways = new int[n + 1];
		ways[0] = 1;

		for (int sum = 1; sum <= n; sum++) {
			for (int face = 1; face <= 6 && face <= sum; face++) {
				ways[sum] = (int) ((ways[sum] + (long) ways[sum - face]) % MOD);
			}
		}

		System.out.println(ways[n]);
	}
}
