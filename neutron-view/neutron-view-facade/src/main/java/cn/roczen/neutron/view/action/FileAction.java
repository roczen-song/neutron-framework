package cn.roczen.neutron.view.action;

import cn.roczen.neutron.annotation.Action;
import cn.roczen.neutron.view.option.selector.FileSelectorFilter;
import cn.roczen.neutron.view.option.selector.FileSelectorFilters;
import cn.roczen.neutron.view.option.selector.FileSelectorOption;
import cn.roczen.neutron.view.window.IWebviewWindowOperation;

import java.io.File;
import java.util.List;

@Action("file")
public class FileAction {

    public List<String> openFileSelector(IWebviewWindowOperation operation, FileSelectorOption option) {
        return operation.openFileSelector(option).stream().map(File::getAbsolutePath).toList();
    }
}
