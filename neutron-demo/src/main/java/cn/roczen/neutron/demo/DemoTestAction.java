package cn.roczen.neutron.demo;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.model.Status;
import cn.roczen.neutron.view.model.Point;
import cn.roczen.neutron.view.option.WindowOption;

import java.util.List;
import java.util.Map;

@Action("demo")
@SuppressWarnings("unused")
public class DemoTestAction {

    public Status testEnum() {
        return Status.ENABLED;
    }

    public WindowOption.WindowType testInnerEnum() {
        return WindowOption.WindowType.TITLELESS;
    }

    public String testComplex(Point point, Point[] points, List<Point> pointList, Map<String, Point> map) {
        return "hello world4" + point;
    }

    public int testInt() {
        return 1;
    }

    public long testLong() {
        return 1L;
    }
    @SuppressWarnings("emptyMethod")
    public void testModel(TestModel model) {
    }

    @SuppressWarnings("emptyMethod")
    public void testModelArray(TestModel[] model) {
    }

    public TestModel[] testModelArrayReturn(TestModel[] model) {
        return new TestModel[0];
    }


    public String testListInteger(List<Integer> name) {
        return "hello world2";
    }

    public String testArrayString(List<String> name) {
        return "hello world2";
    }

    public String testMulti(String name, int age) {
        return "hello world3";
    }


}
