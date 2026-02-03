package cn.iocoder.yudao.module.optical.dal.dataobject.fitting;

import java.math.BigDecimal;
import java.time.LocalDate;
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
 * 配镜信息 DO
 *
 * @author 芋道源码
 */
@TableName("optical_fitting")
@KeySequence("optical_fitting_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL
                                    // 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FittingDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 顾客ID
     */
    private Long customerId;

    /**
     * 镜架ID
     *
     * 枚举 {@link TODO optical_frame_type 对应的类}
     */
    private Long frameId;

    /**
     * 镜片ID
     *
     * 枚举 {@link TODO optical_lens_type 对应的类}
     */
    private Long lensId;

    /**
     * 右眼S球镜(D)
     */
    private BigDecimal rightSph;

    /**
     * 右眼C柱镜(DC)
     */
    private BigDecimal rightCyl;

    /**
     * 右眼A轴位(1-180)
     */
    private BigDecimal rightAxis;

    /**
     * 右眼加光平均值(ADD)
     */
    private BigDecimal rightAdd;

    /**
     * 左眼S球镜(D)
     */
    private BigDecimal leftSph;

    /**
     * 左眼C柱镜(DC)
     */
    private BigDecimal leftCyl;

    /**
     * 左眼A轴位(1-180)
     */
    private BigDecimal leftAxis;

    /**
     * 左眼加光平均值(ADD)
     */
    private BigDecimal leftAdd;

    /**
     * 瞳距(mm)
     */
    private BigDecimal pd;

    /**
     * 配镜总价(元)
     */
    private BigDecimal price;

    /**
     * 配镜日期
     */
    private LocalDate fittingDate;

    /**
     * 配镜图片URL
     */
    private String imageUrl;

    /**
     * 备注
     */
    private String remark;
}
