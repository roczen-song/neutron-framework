package cn.roczen.neutron.view.option.selector;

import lombok.Getter;
import lombok.Setter;

import java.util.*;
import java.util.stream.Collectors;

@Getter
@Setter
public class FileSelectorFilter {
    protected String name;
    protected List<String> extensions = new ArrayList<>();

    public FileSelectorFilter() {
    }

    public FileSelectorFilter(String name, List<String> extensions) {
        this.extensions = new ArrayList<>(extensions);
        this.name = name;
    }

    public FileSelectorFilter(String name, String... extensions) {
        this.extensions = Arrays.stream(extensions).collect(Collectors.toList());
        this.name = name;
    }

    public static FileSelectorFilter IMAGE = new FileSelectorFilter("image", "jpg", "jpeg", "png", "gif", "bmp", "webp");
    public static FileSelectorFilter TEXT = new FileSelectorFilter("text", "txt");
    public static FileSelectorFilter VIDEO = new FileSelectorFilter("video", "mp4", "avi");
    public static FileSelectorFilter AUDIO = new FileSelectorFilter("audio", "wav");
    public static FileSelectorFilter ALL = new FileSelectorFilter("all", "*");
}
