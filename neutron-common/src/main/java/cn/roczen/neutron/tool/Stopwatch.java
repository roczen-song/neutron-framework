package cn.roczen.neutron.tool;

import cn.roczen.neutron.functional.Executor;
import org.jspecify.annotations.NonNull;

public class Stopwatch {
    protected final long start;

    public Stopwatch() {
        start = System.nanoTime();
    }

    public long stop() {
        return System.nanoTime() - start;
    }

    public static long execute(@NonNull Executor executor) {
        return execute(new Stopwatch(), executor);
    }

    public static long execute(@NonNull Stopwatch stopwatch, @NonNull Executor executor) {
        executor.execute();
        return stopwatch.stop();
    }
}
