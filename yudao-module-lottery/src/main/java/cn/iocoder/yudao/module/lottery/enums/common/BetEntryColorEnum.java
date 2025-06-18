package cn.iocoder.yudao.module.lottery.enums.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BetEntryColorEnum {

    BLUE(1),

    RED(2),

    GREEN(3);

    /**
     * 颜色
     */
    private final Integer color;

}
