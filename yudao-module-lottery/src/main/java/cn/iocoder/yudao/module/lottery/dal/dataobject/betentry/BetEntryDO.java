package cn.iocoder.yudao.module.lottery.dal.dataobject.betentry;

import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 投注条目 DO
 *
 * @author 芋道源码
 */
@TableName("lo_bet_entry")
@KeySequence("lo_bet_entry_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL
                                 // 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BetEntryDO extends BaseDO {

    /**
     * 主键
     */
    @TableId
    private Long id;
    /**
     * 投注条目的值
     */
    private String value;
    /**
     * 地区
     *
     * 枚举 {@link TODO lo_region_enum 对应的类}
     */
    private String region;
    /**
     * 颜色
     *
     * 枚举 {@link TODO lo_bet_entry_color_enum 对应的类}
     */
    private String color;
    /**
     * 类型
     *
     * 枚举 {@link TODO lo_bet_entry_type_enum 对应的类}
     */
    private String type;
    /**
     * 排序顺序
     */
    private Integer sortOrder;


}
