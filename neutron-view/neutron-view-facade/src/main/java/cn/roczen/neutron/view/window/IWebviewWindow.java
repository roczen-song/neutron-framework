package cn.roczen.neutron.view.window;

import cn.roczen.neutron.annotation.Autowiredable;
import cn.roczen.neutron.tool.FileTool;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.view.model.Margin;
import cn.roczen.neutron.view.model.Point;

@Autowiredable
public interface IWebviewWindow {

    String uuid();

    String name();

    void load(String url);

    void execute(String script);

    @SuppressWarnings("unused")
    void show();

    @SuppressWarnings("unused")
    void send(String s);

    @SuppressWarnings("unused")
    Margin getMargin();

    @SuppressWarnings("unused")
    Point getLocation();

    void dispose();

    default void loadScriptFile(String path) {
        var script = FileTool.read(path);
        loadScript(script);
    }

    default void loadScript(String script) {
        var builder = new NeutronStringBuilder();
        builder.append("var script = document.createElement('script');").newline()
                .append("script.type='text/javascript';").newline()
                .append("script.innerHTML=").quotes(NeutronStringBuilder.QuoteLevel.BACK, script).newline()
                .append("document.head.appendChild(script);");
        execute(builder.toString());
    }
}
