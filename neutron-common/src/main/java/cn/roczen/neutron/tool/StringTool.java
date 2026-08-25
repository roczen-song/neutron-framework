package cn.roczen.neutron.tool;


import lombok.SneakyThrows;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class StringTool {

    public static String uuid() {
        return UUID.randomUUID().toString();
    }

    public static boolean isNotEmpty(@Nullable String string) {
        return !isEmpty(string);
    }

    public static boolean isEmpty(@Nullable StringBuilder string) {
        return string == null || string.isEmpty();
    }

    public static boolean isEmpty(@Nullable String string) {
        return string == null || string.trim().isEmpty();
    }

    public static String join(@NonNull String separator, @NonNull Stream<String> stream) {
        return join(separator, stream.toArray(String[]::new));
    }

    public static String join(@NonNull Stream<String> stream) {
        return join(stream.toArray(String[]::new));
    }

    public static String join(@NonNull String separator, @NonNull Collection<String> collection) {
        return join(separator, collection.toArray(new String[0]));
    }

    public static String join(@NonNull Collection<String> collection) {
        return join(",", collection.toArray(new String[0]));
    }

    public static String join(@NonNull String... array) {
        return join(",", array);
    }

    public static String join(@NonNull String separator, @NonNull String... array) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            String it = array[i];
            builder.append(it);
            if (i < array.length - 1)
                builder.append(separator);
        }
        return builder.toString();
    }

    @SuppressWarnings("unused")
    public static String toLowerCaseFirstLetter(@NonNull String str) {
        if (isEmpty(str)) return str;

        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    public static void notEmptyThen(@Nullable String string, @NonNull Consumer<String> function) {
        if (isNotEmpty(string)) {
            function.accept(string);
        }
    }

    @SuppressWarnings("unused")
    public static void emptyThen(@Nullable String string, @NonNull Consumer<String> function) {
        if (isEmpty(string)) {
            function.accept(string);
        }
    }

    @SneakyThrows
    @SuppressWarnings("unused")
    public static void emptyThenThrow(@Nullable String string, @NonNull Throwable throwable) {
        if (isEmpty(string)) {
            throw throwable;
        }
    }

    @SuppressWarnings("unused")
    public static String emptyOrDefault(@Nullable String value, @NonNull String defaultValue) {
        return isEmpty(value) ? defaultValue : value;
    }

    @SuppressWarnings("unused")
    public static String add2BothEnds(@NonNull String string, @NonNull String value) {
        return value + string + value;
    }

    @SuppressWarnings("unused")
    public static String getStartsWith(@NonNull String path, @NonNull String prefix) {
        return path.startsWith(prefix) ? path : prefix + path;
    }
}
