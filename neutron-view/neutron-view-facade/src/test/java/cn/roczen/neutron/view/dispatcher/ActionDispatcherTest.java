package cn.roczen.neutron.view.dispatcher;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.manager.ActionManager;
import cn.roczen.neutron.tool.StringTool;
import cn.roczen.neutron.view.model.Request;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;

@Slf4j
class ActionDispatcherTest {
    @Action("test")
    static class TestAction {
        String testMethod1(Request request, String testArg) {
            return "request:{$request} -- $testArg";
        }
    }

    //    @Test
    void test() {
        var manager = new ActionManager();

        manager.register(new TestAction());
        var dispatcher = new ActionDispatcher(manager);
        Request request = new Request();
        request.setUuid(StringTool.uuid());
        request.setExecutor("test.testMethod1");
        request.setArgs(new Object[]{"testArgString", Boolean.FALSE});
        var response = dispatcher.dispatch(new WebviewWindow(), request);
        log.info("response:$response");
    }

    @Test
    void getActionCallScriptsTest() {
        var manager = new ActionManager();

        manager.register(new TestAction());
        var dispatcher = new ActionDispatcher(manager);
        var actionScripts = dispatcher.getActionCallScripts();
        log.info(actionScripts);
    }
}
