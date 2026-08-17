package cn.roczen.neutron.tool;

import cn.roczen.neutron.functional.Executor;

public class Stopwatch {
    protected final long start;

    public Stopwatch() {
        start = System.nanoTime();
    }

    public long stop() {
        return System.nanoTime() - start;
    }

    public static long execute(Executor executor) {
        return execute(new Stopwatch(), executor);
    }

    public static long execute(Stopwatch stopwatch, Executor executor) {
        executor.execute();
        return stopwatch.stop();
    }
}
