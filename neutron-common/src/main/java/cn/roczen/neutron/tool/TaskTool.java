package cn.roczen.neutron.tool;


import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.function.Function;

@Slf4j
public class TaskTool {
    public static String queryPidOfPort(String port) {
        return executeSync("netstat -aon|findstr \"" + port + "\"", string -> {
            if (!RegexTool.match(string, ".*" + port + ".*LISTENING.*\\d{4,6}\n[\\s\\S]*")) return null;
            return RegexTool.queryOne(string, ".*" + port + ".*LISTENING\\s+(\\d{4,6})\n");
        });
    }

    public static Process kill(String pid) {
        if (StringTool.isEmpty(pid)) return null;
        return execute("taskkill /F /PID " + pid);
    }

    public static <T> void once(Consumer<T> consumer, T context, long time) {
        try (ScheduledExecutorService service = Executors.newSingleThreadScheduledExecutor()) {
            Runnable runnable = () -> consumer.accept(context);
            service.schedule(runnable, time, TimeUnit.SECONDS);
            service.shutdown();
        }
    }

    public static Process execute(String command) {
        return execute(command, null, null);
    }

    public static String executeSync(String command, Function<String, String> handle) {
        return executeSync(command, null, handle);
    }

    public static String executeSync(String command, File dictionary, Function<String, String> handle) {
        var stringBuilder = new NeutronStringBuilder();
        try {
            String c = String.format("cmd /c %s", command);
            ProcessBuilder builder = new ProcessBuilder();
            builder.command(c.split(" "));
            builder.directory(dictionary);
            var process = builder.start();
            try (var reader = process.inputReader()) {
                String temp;
                while ((temp = reader.readLine()) != null) {
                    stringBuilder.append(temp).newline();
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        String result = stringBuilder.toString();
        if (handle != null) result = handle.apply(result);
        return result;
    }

    public static Process execute(String command, File dictionary, Consumer<String> consumer) {
        String c = "cmd /c " + command;
        ProcessBuilder builder = new ProcessBuilder();
        builder.command(c.split(" "));
        builder.directory(dictionary);
        var thread = new ExecuteRunnable(builder, consumer);
        thread.start();
        return thread.process;
    }

    private static class ExecuteRunnable extends Thread {
        private Process process;
        private final ProcessBuilder builder;
        private final Consumer<String> consumer;

        ExecuteRunnable(ProcessBuilder builder, Consumer<String> consumer) {
            this.builder = builder;
            this.consumer = consumer;
        }

        @Override
        public void run() {
            try {
                process = builder.start();
                String temp;
                try (var reader = process.inputReader()) {
                    while ((temp = reader.readLine()) != null) {
                        if (consumer != null) consumer.accept(temp);
                    }
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static void test() {
        ProcessBuilder processBuilder = new ProcessBuilder("cmd", "/c", "ipconfig", "/all");
        try {
            Process process = processBuilder.start();
            try (var reader = process.inputReader()) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            log.info(e.getMessage());
        }
    }
}
