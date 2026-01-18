package cn.iocoder.yudao.module.optical.controller.admin.customer.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 眼镜门店-顾客信息分页 Request VO")
@Data
public class CustomerPageReqVO extends PageParam {

    @Schema(description = "顾客姓名", example = "张三")
    private String name;

    @Schema(description = "用户性别")
    private Integer sex;

    @Schema(description = "年龄")
    private Integer age;

    @Schema(description = "手机号码")
    private String mobile;

    @Schema(description = "省市区ID")
    private Integer area;

    @Schema(description = "联系地址")
    private String address;

    @Schema(description = "当前积分")
    private BigDecimal points;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
