package cn.roczen.neutron.view.manager;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.view.action.WindowAction;
import cn.roczen.neutron.view.dispatcher.ActionDispatcher;
import cn.roczen.neutron.view.model.Request;
import cn.roczen.neutron.view.option.WindowOption;
import org.junit.jupiter.api.Test;

class SwtWindowManagerTest {

    @Action("test")
    public static class TestAction {
        public String testMethod1(Request request, String testArg) {
            return "request:{$request} -- $testArg";
        }

    }


    @Test
    void testCreateWindow() {
        var actionManager = new ActionManager();

        actionManager.register(new TestAction());
        actionManager.register(new WindowAction());
        var dispatcher = new ActionDispatcher(actionManager);
        var manager = new SwtWindowManager(dispatcher);
        var option = WindowOption.builder()
                .type(WindowOption.WindowType.TITLELESS)
                .home("file:///W:/neutron-framework/neutron-home/index.html")
                .title("Test Window")
                .build();
        var window = manager.register(option);
        manager.startUILoop();
    }
}
