package cn.roczen.neutron.view.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Margin {
    protected int top;
    protected int left;
    protected int bottom;
    protected int right;

    public Margin(int leftAndRight, int topAndBottom) {
        this.left = leftAndRight;
        this.right = leftAndRight;
        this.top = topAndBottom;
        this.bottom = topAndBottom;
    }
}
