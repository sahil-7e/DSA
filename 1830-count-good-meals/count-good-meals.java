
class Solution {
    public int countPairs(int[] deliciousness) {
        final int MOD = 1_000_000_007;

        Map<Integer, Integer> map = new HashMap<>();
        long count = 0;

        for (int num : deliciousness) {
            for (int power = 1; power <= (1 << 22); power <<= 1) {
                int complement = power - num;

                count = (count + map.getOrDefault(complement, 0)) % MOD;
            }

            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        return (int) count;
    }
}
