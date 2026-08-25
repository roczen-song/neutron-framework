package cn.roczen.neutron.tool;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;


public class Template {
    public final static String DELIMITER = "/";


    public static String join(@NonNull Collection<?> collection) {
        return join(collection, ", ");
    }

    public static String join(@NonNull Collection<?> collection,@NonNull  String separator) {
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

    private static String getDefaultString(@Nullable Object object) {
        return switch (object) {
            case null -> "";
            case String string -> string;
            case Class<?> clazz -> clazz.getSimpleName();
            case Collection<?> collection -> join(collection);
            default -> object.toString();
        };
    }
}
