package cn.roczen.neutron.view.window;

import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.event.NeutronWindowOpenEvent;
import cn.roczen.neutron.view.manager.NeutronListenerManager;
import cn.roczen.neutron.view.manager.SwtWindowManager;
import cn.roczen.neutron.view.model.Dimension;
import cn.roczen.neutron.view.model.Margin;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.option.WindowOption;
import cn.roczen.neutron.view.option.selector.FileSelectorOpenOption;
import cn.roczen.neutron.view.option.selector.FileSelectorOption;
import cn.roczen.neutron.view.option.selector.FileSelectorSaveOption;
import cn.roczen.neutron.view.repository.NeutronRepository;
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
    protected final Display display;
    protected final String uuid = UUID.randomUUID().toString();
    protected final WindowOption option;
    @Getter
    protected final Shell shell;
    protected final Browser browser;
    protected final FillLayout layout;
    protected final SwtWindowInfo info = new SwtWindowInfo(new Point(), new Dimension());

    public SwtWindow(SwtWindowManager manager, ActionDispatcher dispatcher, WindowOption option) {
        display = manager.getDisplay();
        this.option = option;
        shell = createShell(display);
        shell.addControlListener(new SwtControlListener(this, shell, info.location(), info.size()));
        shell.setText(option.getTitle());
        browser = new Browser(shell, SWT.EDGE);
        browser.pack();
        layout = new FillLayout();
        setShellStyle();
        new JavaBridgeFunction(browser, this, dispatcher);
        browser.addProgressListener(new SwtWindowProgressAdapter(this));
        browser.addOpenWindowListener(_ -> NeutronListenerManager.publish(new NeutronWindowOpenEvent(SwtWindow.this, "", false)));
        shell.addDisposeListener(_ -> manager.unregister(uuid));
        this.load(option.getHome());
        shell.open();
    }


    private void setShellStyle() {
        layout.marginWidth = 0;
        layout.marginHeight = 0;
        shell.setLayout(layout);
        NeutronRepository.instance().get("window." + name() + ".location", Point.class).ifPresentOrElse(l -> {
            shell.setLocation((int) l.getX(), (int) l.getY());
            this.info.location().set(l);
        }, () -> {
            var l = option.getLocation();
            shell.setLocation((int) l.getX(), (int) l.getY());
            this.info.location().set(l);
        });
        NeutronRepository.instance().get("window." + name() + ".size", Dimension.class).ifPresentOrElse(s -> {
            shell.setSize((int) s.getWidth(), (int) s.getHeight());
            this.info.size().set(s);
        }, () -> {
            var d = option.getDimension();
            shell.setSize((int) d.getWidth(), (int) d.getHeight());
            this.info.size().set(d);
        });
    }

    protected Shell createShell(Display display) {
        return switch (option.getType()) {
            case TITLELESS -> new Shell(display, SWT.NO_TRIM);
            case MODAL -> new Shell(display, SWT.DIALOG_TRIM | SWT.APPLICATION_MODAL | SWT.RESIZE);
            default -> new Shell(display);
        };
    }


    @Override
    public String uuid() {
        return uuid;
    }

    @Override
    public String name() {
        return option.getTitle();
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
        return this.info.location();
    }

    @Override
    public void setLocation(Point location) {
        display.asyncExec(() -> shell.setLocation((int) location.getX(), (int) location.getY()));
    }

    @Override
    public Dimension getSize() {
        return this.info.size();
    }

    @Override
    public void setSize(Dimension size) {
        display.asyncExec(() -> shell.setSize((int) size.getWidth(), (int) size.getHeight()));
        this.info.size().set(size);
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
        return switch (option) {
            case FileSelectorOpenOption o -> openFileOpenSelector(o);
            case FileSelectorSaveOption o -> openFileSaveSelector(o);
            default -> throw new IllegalStateException("FileSelector : Unexpected Class: " + option.getClass());
        };
    }

    protected List<File> openFileOpenSelector(FileSelectorOpenOption option) {
        var style = SWT.OPEN;
        if (option.isMultiple()) style |= SWT.MULTI;
        FileDialog dialog = new FileDialog(shell, style);
        dialog.setText(option.getTitle());
        dialog.setFilterNames(option.getFilterNames());
        dialog.setFilterExtensions(option.getExtensions());
        dialog.open();
        var root = dialog.getFilterPath();
        return Arrays.stream(dialog.getFileNames()).map(it -> new File(root + "\\" + it)).toList();
    }

    protected List<File> openFileSaveSelector(FileSelectorSaveOption option) {
        var style = SWT.SAVE;
        FileDialog dialog = new FileDialog(shell, style);
        dialog.setFileName(option.getName());
        dialog.open();
        var root = dialog.getFilterPath();
        return Arrays.stream(dialog.getFileNames()).map(it -> new File(root + "\\" + it)).toList();
    }
}
