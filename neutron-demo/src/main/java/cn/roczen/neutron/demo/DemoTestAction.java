package cn.roczen.neutron.demo;

import cn.roczen.neutron.action.NeutronAction;
import cn.roczen.neutron.annotation.Action;

import java.awt.*;
import java.util.List;

@Action("demo")
public class DemoTestAction {
    public String[] testAutowired(NeutronAction action) {
        return new String[]{action.version()};
    }

    public TestModel[] testModelArrayReturn(TestModel[] model) {
        return new TestModel[0];
    }

    public void testModelArray(TestModel[] model) {
        return;
    }

    public void testModel(TestModel model) {
        return;
    }

    public int testInt() {
        return 1;
    }

    public String testArrayInteger(List<Integer> name) {
        return "hello world2";
    }

    public String testArrayString(List<String> name) {
        return "hello world2";
    }

    public String test() {
        return "hello world";
    }

    public String test2(String name) {
        return "hello world2";
    }

    public String test3(String name, int age) {
        return "hello world3";
    }

    public String test4(Point point) {
        return "hello world4" + point;
    }

}
