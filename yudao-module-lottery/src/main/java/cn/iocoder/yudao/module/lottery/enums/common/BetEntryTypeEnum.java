package cn.iocoder.yudao.module.lottery.enums.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BetEntryTypeEnum {

    COLOR_BALL(1),

    ZODIC(2),

    NUMBER_INTERVAL(3);

    /**
     * 类型
     */
    private final Integer type;
}
