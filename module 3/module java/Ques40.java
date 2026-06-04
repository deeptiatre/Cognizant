import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Ques40 {
    public static void main(String[] args) {
        Instant start = Instant.now();
        List<Thread> list = new ArrayList<>();
        for (int i = 0; i < 100000; i++) {
            Thread t = Thread.startVirtualThread(() -> {});
            list.add(t);
        }
        for (Thread t : list) {
            try {
                t.join();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Instant end = Instant.now();
        System.out.println(Duration.between(start, end).toMillis() + " ms");
    }
}
