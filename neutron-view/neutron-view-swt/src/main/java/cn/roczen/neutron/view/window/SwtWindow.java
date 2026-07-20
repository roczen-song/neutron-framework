package cn.roczen.neutron.view.window;

import cn.roczen.neutron.tool.FileTool;
import cn.roczen.neutron.tool.NeutronStringBuilder;
import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.manager.SwtWindowManager;
import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Margin;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.option.WindowOption;
import cn.roczen.neutron.view.option.selector.FileSelectorOption;
import cn.roczen.neutron.view.option.selector.FileSelectorOptionType;
import lombok.Getter;
import org.eclipse.swt.SWT;
import org.eclipse.swt.browser.Browser;
import org.eclipse.swt.layout.FillLayout;
import org.eclipse.swt.widgets.Display;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.Shell;

import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;


public class SwtWindow implements IWebviewWindow, IWebviewWindowControl, IWebviewWindowOperation {
    protected Display display;
    protected String uuid = UUID.randomUUID().toString();
    protected final WindowOption option;
    @Getter
    protected final Shell shell;
    protected final Browser browser;
    protected final FillLayout layout;

    public SwtWindow(SwtWindowManager manager, ActionDispatcher dispatcher, WindowOption option) {
        display = manager.getDisplay();
        this.option = option;
        shell = createShell(display);
        shell.setText(option.getTitle());
        browser = new Browser(shell, SWT.EDGE);
        browser.pack();
        layout = new FillLayout();
        setShellStyle();
        var bridge = new JavaBridgeFunction(browser, this, dispatcher);
        browser.addProgressListener(new SwtWindowProgressAdapter(this, dispatcher));
        this.load(option.getHome());
        shell.addDisposeListener(e -> manager.unregister(uuid));
        shell.open();
    }


    private void setShellStyle() {
        layout.marginWidth = 0;
        layout.marginHeight = 0;
        shell.setLayout(layout);
        shell.setSize((int) option.getDimension().getWidth(), (int) option.getDimension().getHeight());

        if (option.getType() == WindowOption.WindowType.TITLELESS && option.isResizable()) {
            new MoveBridgeFunction(browser);
            shell.addMouseMoveListener(System.out::println);
        }

    }

    protected Shell createShell(Display display) {
        return switch (option.getType()) {
            case TITLELESS -> new Shell(display, SWT.NONE);
            case MODAL -> new Shell(display, SWT.DIALOG_TRIM | SWT.APPLICATION_MODAL | SWT.RESIZE);
            default -> new Shell(display);
        };
    }

    protected void loadScriptFile(String path) {
        var script = FileTool.read(path);
        loadScript(script);
    }

    protected void loadScript(String script) {
        var builder = new NeutronStringBuilder();
        builder.append("var script = document.createElement('script');").newline().append("script.type='text/javascript';").newline().append("script.innerHTML=").quotes(NeutronStringBuilder.QuoteLevel.BACK, script).newline().append("document.head.appendChild(script);");
        execute(builder.toString());
    }

    @Override
    public String uuid() {
        return uuid;
    }

    @Override
    public void load(String url) {
        this.browser.setUrl(url);
    }

    @Override
    public void execute(String script) {
        browser.execute(script);
    }

    @Override
    public void show() {

    }

    @Override
    public void send(String s) {

    }

    @Override
    public Margin getMargin() {
        return new Margin(layout.marginWidth, layout.marginHeight);
    }

    @Override
    public Point getLocation() {
        var l = shell.getLocation();
        return new Point(l.x, l.y);
    }

    @Override
    public void setLocation(Point location) {
        shell.setLocation((int) location.getX(), (int) location.getY());
    }

    @Override
    public Dimension getSize() {
        var size = shell.getSize();
        return new Dimension(size.x, size.y);
    }

    @Override
    public void setSize(Dimension size) {
        shell.setSize((int) size.getWidth(), (int) size.getHeight());
    }

    @Override
    public void dispose() {
        shell.dispose();
    }

    @Override
    public void minimize() {
        shell.setMinimized(true);
    }

    @Override
    public void maximize(boolean maximized) {
        shell.setMaximized(maximized);
    }

    @Override
    public boolean isMaximized() {
        return shell.getMaximized();
    }

    @Override
    public void close() {
        dispose();
    }

    @Override
    public List<File> openFileSelector(FileSelectorOption option) {
        var style = option.getType() == FileSelectorOptionType.OPEN ? SWT.OPEN : SWT.SAVE;
        if (option.isMultiple()) style |= SWT.MULTI;
        FileDialog dialog = new FileDialog(shell, style);
        dialog.setText(option.getTitle());
        dialog.setFilterNames(option.getFilters().getFilterNames());
        dialog.setFilterExtensions(option.getFilters().getExtensions());
        if (option.getType() == FileSelectorOptionType.SAVE) dialog.setFileName(option.getSaveName());
        dialog.open();
        var root = dialog.getFilterPath();
        return Arrays.stream(dialog.getFileNames()).map(it -> new File(root + "\\" + it)).toList();
    }
}
