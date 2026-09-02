package cn.roczen.neutron.tool;

import org.jspecify.annotations.NonNull;

import java.util.Collection;
import java.util.List;
import java.util.Objects;

@SuppressWarnings("unused")
public class NeutronStringBuilder {
    public final static String DELIMITER = "/";
    public final static String NEWLINE_CHARACTER = "\n";
    public final static String SPACE = " ";
    public final static String COLON = ":";
    public final static String SEMICOLON = ";";
    public final static List<String> QUOTES = List.of("'", "\"", "`");
    public final static List<List<String>> BRACKETS = List.of(List.of("(", ")"), List.of("[", "]"), List.of("{", "}"), List.of("<", ">"));
    protected final StringBuilder builder;

    public enum BracketLevel {
        SMALL(0), MEDIUM(1), LARGE(2), EXTRA(3);
        private final int index;

        BracketLevel(int index) {
            this.index = index;
        }
    }

    public enum QuoteLevel {
        SINGLE(0), DOUBLE(1), BACK(2);
        private final int index;

        QuoteLevel(int index) {
            this.index = index;
        }
    }

    public NeutronStringBuilder join(@NonNull Collection<String> collection) {
        builder.append(StringTool.join(collection));
        return this;
    }

    public NeutronStringBuilder join(@NonNull String[] array) {
        builder.append(StringTool.join(array));
        return this;
    }


    public NeutronStringBuilder(@NonNull String string) {
        this.builder = new StringBuilder(string);
    }

    public NeutronStringBuilder() {
        this.builder = new StringBuilder();
    }

    public NeutronStringBuilder append(String string) {
        this.builder.append(string);
        return this;
    }

    public NeutronStringBuilder append(Object object) {
        this.builder.append(object.toString());
        return this;
    }

    public NeutronStringBuilder append(Object... object) {
        this.append(",", object);
        return this;
    }

    public NeutronStringBuilder append(String delimiter, Object... object) {
        for (int i = 0; i < object.length; i++) {
            this.append(object[i]);
            if (i != object.length - 1) {
                this.append(delimiter);
            }
        }
        return this;
    }

    public NeutronStringBuilder delimiter() {
        this.builder.append(DELIMITER);
        return this;
    }

    public NeutronStringBuilder quotes(QuoteLevel level, String content) {
        this.builder.append(QUOTES.get(level.index));
        this.builder.append(content);
        this.builder.append(QUOTES.get(level.index));
        return this;
    }

    public NeutronStringBuilder quote(QuoteLevel level) {
        this.builder.append(QUOTES.get(level.index));
        return this;
    }

    public NeutronStringBuilder brackets(String content) {
        return brackets(BracketLevel.SMALL, content);
    }

    @SuppressWarnings("UnusedReturnValue")
    public NeutronStringBuilder brackets(BracketLevel level, String content) {
        this.builder.append(BRACKETS.get(level.index).getFirst());
        this.builder.append(content);
        this.builder.append(BRACKETS.get(level.index).getLast());
        return this;
    }

    public NeutronStringBuilder bracketStart(BracketLevel level) {
        this.builder.append(BRACKETS.get(level.index).getFirst());
        return this;
    }

    public NeutronStringBuilder bracketEnd(BracketLevel level) {
        this.builder.append(BRACKETS.get(level.index).getLast());
        return this;
    }

    public NeutronStringBuilder colon() {
        this.builder.append(COLON);
        return this;
    }

    public NeutronStringBuilder semicolon() {
        this.builder.append(SEMICOLON);
        return this;
    }

    public NeutronStringBuilder newline() {
        return newline(1);
    }

    public NeutronStringBuilder newline(int count) {
        this.builder.repeat(Objects.requireNonNull(NEWLINE_CHARACTER), Math.max(0, count));
        return this;
    }

    @SuppressWarnings("UnusedReturnValue")
    public NeutronStringBuilder space(String... content) {
        for (int i = 0; i < content.length; i++) {
            this.append(content[i]);
            if (i != content.length - 1) {
                this.space(1);
            }
        }
        return this;
    }

    public NeutronStringBuilder comments(String content) {
        return comments(content, 0);
    }

    public NeutronStringBuilder comments(String content, int type) {
        switch (type) {
            case 0:
                this.space("//", content);
                break;
            case 1:
                this.space("/*", content, "*/");
                break;
            default:
                this.append(content);
        }
        return this;
    }

    public NeutronStringBuilder space() {
        return this.space(1);
    }

    public NeutronStringBuilder space(int count) {
        this.builder.repeat(SPACE, count);
        return this;
    }

    public NeutronStringBuilder table() {
        return this.space(4);
    }

    public NeutronStringBuilder table(int count) {
        for (int i = 0; i < count; i++) {
            this.table();
        }
        return this;
    }

    public NeutronStringBuilder delete(int start, int end) {
        this.builder.delete(start, end);
        return this;
    }

    public NeutronStringBuilder deleteLast(int count) {
        var length = length();
        this.builder.delete(length - count, length);
        return this;
    }

    public int length() {
        return this.builder.length();
    }

    @Override
    public String toString() {
        return builder.toString();
    }
}
