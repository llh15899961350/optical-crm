package cn.iocoder.yudao.module.optical.dal.dataobject.customer;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.KeySequence;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.mybatis.core.dataobject.BaseDO;
import cn.iocoder.yudao.module.system.enums.common.SexEnum;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * 眼镜门店-顾客信息 DO
 *
 * @author 芋道源码
 */
@TableName("optical_customer")
@KeySequence("optical_customer_seq") // 用于 Oracle、PostgreSQL、Kingbase、DB2、H2 数据库的主键自增。如果是 MySQL
                                     // 等数据库，可不写。
@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDO extends BaseDO {

    /**
     * 主键ID
     */
    @TableId
    private Long id;

    /**
     * 顾客姓名
     */
    private String name;

    /**
     * 用户性别 枚举类 {@link SexEnum}
     */
    private Integer sex;

    /**
     * 年龄
     */
    private Integer age;

    /**
     * 手机号码
     */
    private String mobile;

    /**
     * 当前积分
     */
    private BigDecimal points;

    /**
     * 省市区ID
     */
    private Integer areaId;

    /**
     * 联系地址
     */
    private String address;

    /**
     * 顾客状态
     *
     * 枚举 {@link CommonStatusEnum}
     */
    private Integer status;

}
