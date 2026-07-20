package cn.roczen.neutron.plugin.dev.node.executor;

import lombok.Getter;
import lombok.Setter;
import lombok.SneakyThrows;
import lombok.experimental.Accessors;
import lombok.extern.slf4j.Slf4j;

import java.io.File;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.LinkedList;
import java.util.function.Consumer;

@Slf4j
@Setter
@Accessors(chain = true)
public class CommandExecutor extends Thread {
    private CommandExecutorType type = CommandExecutorType.CMD;
    private LinkedList<String> commands;
    private File root;
    private Consumer<String> onReadLine;

    public CommandExecutor() {
    }

    public CommandExecutor(CommandExecutorType type) {
        this.type = type;
    }

    @SneakyThrows
    public void execute() {
        for (int i = type.getCommands().length - 1; i >= 0; i--) {
            commands.addFirst(type.getCommands()[i]);
        }
        ProcessBuilder builder = new ProcessBuilder(commands);
        builder.directory(root);
        builder.redirectErrorStream(true);
        var process = builder.start();
        var reader = process.inputReader(Charset.forName("GBK"));
        try (reader) {
            String temp;
            while ((temp = reader.readLine()) != null) {
                log.debug(temp);
                onReadLine.accept(temp);
            }
        }
    }


    public CommandExecutor setCommands(Collection<String> commands) {
        this.commands = new LinkedList<>();
        for (String command : commands) {
            if (command.isEmpty()) continue;
            this.commands.add(command);
        }
        return this;
    }

    public CommandExecutor setCommands(String[] commands) {
        this.commands = new LinkedList<>();
        for (String command : commands) {
            if (command.isEmpty()) continue;
            this.commands.add(command);
        }
        return this;
    }

    public CommandExecutor setCommands(String commands) {
        return setCommands(commands.split(" "));
    }

    public CommandExecutor addCommand(String command) {
        this.commands.add(command);
        return this;
    }

    @Override
    public void run() {
        this.execute();
    }

    @Getter
    public enum CommandExecutorType {
        CMD(new String[]{"cmd", "/k"}), POWERSHELL(new String[]{"powershell", "/k"});
        private final String[] commands;

        CommandExecutorType(String[] commands) {
            this.commands = commands;
        }
    }
}
