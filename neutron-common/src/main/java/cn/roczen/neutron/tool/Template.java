package cn.roczen.neutron.tool;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;


public class Template {
    public static String DELIMITER = "/";
    public static String NEWLINE_CHARACTER = "\n";


    public static String join(Collection<?> collection) {
        return join(collection, ", ");
    }

    public static String join(Collection<?> collection, String separator) {
        var builder = new StringBuilder();
        var i = new AtomicInteger();
        var lastIndex = collection.size() - 1;
        collection.forEach(it -> {
            builder.append(getDefaultString(it));
            if (i.getAndIncrement() != lastIndex) {
                builder.append(separator);
            }
        });

        return builder.toString();
    }

    private static String getDefaultString(Object object) {
        return switch (object) {
            case null -> "";
            case String string -> string;
            case Class<?> clazz -> clazz.getSimpleName();
            case Collection<?> collection -> join(collection);
            default -> object.toString();
        };
    }
}
