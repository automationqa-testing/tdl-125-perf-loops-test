package demo;

import java.util.List;

/** NEGATIVE: none of these may report triple-for (only two loops deep, or a single for-each). */
public class NegativeCases {
    public int twoDeep(int n) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                total += i * j;
            }
        }
        return total;
    }

    public int forEachOnly(List<Integer> values) {
        int total = 0;
        for (Integer v : values) {
            total += v;
        }
        return total;
    }

    public int forEachInsideFor(int n, List<Integer> values) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            for (Integer v : values) {
                total += v + i;
            }
        }
        return total;
    }
}
