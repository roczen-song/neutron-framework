package cn.roczen.neutron.tool;

import org.jspecify.annotations.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class RegexTool {
    public static boolean match(@NonNull String string, @NonNull String regex) {
        return Pattern.compile(regex).matcher(string).find();
    }

    public static String queryOne(@NonNull String string, @NonNull String regex) {
        var result = query(string, regex);
        return !result.isEmpty() ? result.getFirst() : null;
    }

    public static List<String> query(@NonNull String string, @NonNull String regex) {
        List<String> result = new ArrayList<>();
        var pattern = Pattern.compile(regex);
        var matcher = pattern.matcher(string);
        if (matcher.find()) {
            for (var i = 1; i <= matcher.groupCount(); i++) {
                result.add(matcher.group(i));
            }
        }
        return result;
    }
}
