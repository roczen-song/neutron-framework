package cn.roczen.neutron.plugin.dev.typescript.processor.translate;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TsTypeModel {
    protected String tsType;
    protected Class<?> clazz;
    @Builder.Default
    protected ParameterType type = ParameterType.BASIC;
}
