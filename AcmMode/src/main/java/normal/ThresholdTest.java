package normal;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class ThresholdTest {
    private static final SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final int THREADS = 10;
    private static final int TRIALS = 10000;
    private static final AtomicInteger errors = new AtomicInteger();

    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        for (int i = 0; i < TRIALS; i++) {
            final String time = "2025-08-" + (17 + i % 5) + " 10:00:00"; // 制造差异
            executor.submit(() -> {
                try {
                    Date parsed = format.parse(time);
                    if (!time.equals(format.format(parsed))) {
                        errors.incrementAndGet();
                    }
                } catch (Exception e) {
                    errors.incrementAndGet();
                }
            });
        }
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        System.out.printf("错误率: %.2f%%\n", (errors.get() * 100.0 / TRIALS));
    }
}