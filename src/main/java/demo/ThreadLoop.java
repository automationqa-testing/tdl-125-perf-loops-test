package demo;

/** POSITIVE: a thread started on every iteration. Expect thread-loop. */
public class ThreadLoop {
    public void spawn(int n) {
        for (int i = 0; i < n; i++) {
            new Thread(() -> System.out.println("work")).start();
        }
    }
}
