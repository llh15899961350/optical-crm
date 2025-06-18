package cn.iocoder.yudao.module.lottery.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

public interface ErrorCodeConstants {

    // ========== MarkSix赔率 1-002-029-000 ==========
    ErrorCode BET_ODDS_NOT_EXISTS = new ErrorCode(1_002_029_000, "Mark Six Bet Odds不存在");

    // ========== MarkSix投注条目 1-002-030-000 ==========
    ErrorCode BET_ENTRY_NOT_EXISTS = new ErrorCode(1_002_030_000, "投注条目不存在");

}
