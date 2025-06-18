package cn.iocoder.yudao.module.lottery.dal.dataobject.betodds;

import lombok.*;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalDateTime;
import com.baomidou.mybatisplus.annotation.*;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;

/**
 * Mark Six Bet Odds DO
 *
 * @author 芋道源码
 */
@TableName("lo_bet_odds")
@KeySequence("lo_bet_odds_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BetOddsDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 方案主键
     */
    private Long planId;
    /**
     * 投注赔率
     */
    private BigDecimal odds;


}