package cn.roczen.neutron.tool;

import cn.roczen.neutron.functional.Executor;

public class Timer {
    protected final long start;

    public Timer() {
        start = System.currentTimeMillis();
    }

    public long stop() {
        return System.currentTimeMillis() - start;
    }

    public static long execute(Executor executor) {
        return execute(new Timer(), executor);
    }

    public static long execute(Timer timer, Executor executor) {
        executor.execute();
        return timer.stop();
    }
}
