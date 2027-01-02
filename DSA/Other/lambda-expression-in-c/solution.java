class Solution {
    public static int square(int n) {
        java.util.function.Function<Integer, Integer> sq = x -> x * x;
        return sq.apply(n);
    }
}