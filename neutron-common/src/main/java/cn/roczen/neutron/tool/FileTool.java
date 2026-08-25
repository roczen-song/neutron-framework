package cn.roczen.neutron.tool;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.core.io.ClassPathResource;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.Objects;

@Slf4j
public class FileTool {

    @SneakyThrows
    @SuppressWarnings("unused")
    public static void copy(@NonNull File source, @NonNull File target) {
        var content = read(new FileInputStream(source));
        write(target, content);
    }

    @SuppressWarnings("unused")
    public static void write(@NonNull String path, @NonNull String content) {
        write(new File(path), content, false);
    }

    public static void write(@NonNull File file, @NonNull String content) {
        write(file, content, false);
    }

    public static void createDictionary(@NonNull File file) {
        if (!file.exists()) {
            var res = file.mkdirs();
            if (!res) log.info("Create Dir Failed : ${}", file.getPath());
        }
    }

    @SneakyThrows
    public static void create(@NonNull File file) {
        if (!file.exists()) {
            var res = file.createNewFile();
            if (!res) log.info("Create File Failed : {}", file.getPath());
        }
    }

    public static void delete(@NonNull File file) {
        if (file.exists()) {
            var res = file.delete();
            if (!res) log.info("File Delete Failed : {}", file.getPath());
        }
    }

    @SneakyThrows
    public static void saveWrite(@NonNull File file, @NonNull String content, boolean append) {
        File tmpFile = new File(file.getAbsolutePath() + ".tmp");
        var contentString = content;
        if (append && file.exists()) {
            contentString = read(file) + contentString;
        }
        write(tmpFile, contentString, append);
        Files.move(tmpFile.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
    }

    @SneakyThrows
    public static void write(@NonNull File file, @NonNull String content, boolean append) {
        if (file.exists()) {
            if (!append) {
                delete(file);
            }
        } else {
            var parent = file.getParentFile();
            if (!parent.exists()) {
                createDictionary(parent);
            }
            create(file);
        }

        try (var writer = new FileWriter(file, append)) {
            writer.write(content);
            writer.flush();
        }

    }

    @SneakyThrows
    @SuppressWarnings("unused")
    public static String readClassPathFile(@NonNull String path) {
        var resource = new ClassPathResource(path);
        try (var input = resource.getInputStream()) {
            return read(input);
        }
    }

    public static String read(@NonNull String path) {
        return read(new File(path));
    }

    @SneakyThrows
    public static String read(@NonNull File file) {
        return read(new FileInputStream(file));
    }

    @SneakyThrows
    public static String read(@NonNull InputStream stream) {
        try (var reader = new BufferedReader(new InputStreamReader(stream))) {
            var builder = new NeutronStringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line).newline();
            }
            return builder.deleteLast(1).toString();
        }
    }


    @SuppressWarnings("unused")
    public static boolean exist(@Nullable File file, String... paths) {
        if (file == null || !file.exists()) return false;
        return new File(file.getPath() + Template.DELIMITER + StringTool.join(Template.DELIMITER, paths))
                .exists();
    }

    @SneakyThrows
    @SuppressWarnings("unused")
    public static void copyFromJar(@NonNull File file, @NonNull File target) {
        if (!file.exists()) return;
        if (!target.exists()) {
            var mkDirResult = target.mkdirs();
            if (!mkDirResult) throw new RuntimeException("Failed to create directory " + target);
        }
        if (file.isDirectory()) {
            Arrays.stream(Objects.requireNonNull(file.listFiles())).forEach(it ->
                    copyFromJar(it, new File("$target.path/$file.path"))
            );
            return;
        }
        try (var input = new FileInputStream(file); var output = new FileOutputStream(target)) {
            byte[] buffer = new byte[2097152];
            int readByte;
            while ((readByte = input.read(buffer)) != -1) {
                output.write(buffer, 0, readByte);
            }
        }
    }

}
