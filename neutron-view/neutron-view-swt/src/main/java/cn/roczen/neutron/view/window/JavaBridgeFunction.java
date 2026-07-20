package cn.roczen.neutron.view.window;


import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.model.Request;
import org.eclipse.swt.browser.Browser;
import org.eclipse.swt.browser.BrowserFunction;
import org.eclipse.swt.widgets.Shell;
import tools.jackson.databind.ObjectMapper;

public class JavaBridgeFunction extends BrowserFunction {
    private final Shell shell;
    protected ActionDispatcher dispatcher;
    protected IWebviewWindow window;
    protected final ObjectMapper mapper;

    public JavaBridgeFunction(Browser browser, IWebviewWindow window, ActionDispatcher dispatcher) {
        super(browser, "$bridge");
        this.dispatcher = dispatcher;
        this.window = window;
        this.shell = browser.getShell();
        this.mapper = new ObjectMapper();
    }

    @Override
    public Object function(Object[] arguments) {
        if (arguments.length == 0) throw new IllegalArgumentException("缺少参数");
        String json =(String) arguments[0];
        Request request;
        try {
            request = mapper.readValue(json, Request.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("参数格式错误");
        }
        var response = dispatcher.dispatch(window, request);
        return mapper.writeValueAsString(response);
    }
}