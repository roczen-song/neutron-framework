package cn.roczen.neutron.tool;


import lombok.SneakyThrows;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Stream;

public class StringTool {

    public static String uuid() {
        return UUID.randomUUID().toString();
    }

    public static boolean isNotEmpty(String string) {
        return !isEmpty(string);
    }

    public static boolean isEmpty(StringBuilder string) {
        return string == null || string.isEmpty();
    }

    public static boolean isEmpty(String string) {
        return string == null || string.trim().isEmpty();
    }

    public static String join(String separator, Stream<String> stream) {
        return join(separator, stream.toArray(String[]::new));
    }

    public static String join(Stream<String> stream) {
        return join(stream.toArray(String[]::new));
    }

    public static String join(String separator, Collection<String> collection) {
        return join(separator, collection.toArray(new String[0]));
    }

    public static String join(Collection<String> collection) {
        return join(",", collection.toArray(new String[0]));
    }

    public static String join(String... array) {
        return join(",", array);
    }

    public static String join(String separator, String... array) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            String it = array[i];
            builder.append(it);
            if (i < array.length - 1)
                builder.append(separator);
        }
        return builder.toString();
    }

    public static String toLowerCaseFirstLetter(String str) {
        if (isEmpty(str)) return str;

        return str.substring(0, 1).toLowerCase() + str.substring(1);
    }

    public static void notEmptyThen(String string, Consumer<String> function) {
        if (isNotEmpty(string)) {
            function.accept(string);
        }
    }

    public static void emptyThen(String string, Consumer<String> function) {
        if (isEmpty(string)) {
            function.accept(string);
        }
    }

    @SneakyThrows
    public static void emptyThenThrow(String string, Throwable throwable) {
        if (isEmpty(string)) {
            throw throwable;
        }
    }

    public static String emptyOrDefault(String value, String defaultValue) {
        return isEmpty(value) ? defaultValue : value;
    }

    public static String add2BothEnds(String string, String value) {
        return value + string + value;
    }

    public static String getStartsWith(String path, String prefix) {
        return path.startsWith(prefix) ? path : prefix + path;
    }
}
