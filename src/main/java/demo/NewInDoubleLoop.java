package demo;

import java.util.ArrayList;
import java.util.List;

/** POSITIVE: objects created inside two nested loops. Expect new-in-double-loop. */
public class NewInDoubleLoop {
    public List<StringBuilder> build(int n) {
        List<StringBuilder> out = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                out.add(new StringBuilder("cell-" + i + "-" + j));
            }
        }
        return out;
    }
}
