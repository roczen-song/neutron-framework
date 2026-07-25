package cn.roczen.neutron.view.window;


import cn.roczen.neutron.annotation.Autowiredable;
import cn.roczen.neutron.view.option.selector.FileSelectorOption;

import java.io.File;
import java.util.List;


@Autowiredable
public interface IWebviewWindowOperation {

    List<File> openFileSelector(FileSelectorOption option);
}
