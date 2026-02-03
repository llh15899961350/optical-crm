package cn.iocoder.yudao.module.optical.controller.admin.fitting.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 配镜信息分页 Request VO")
@Data
public class FittingPageReqVO extends PageParam {

    @Schema(description = "顾客姓名", example = "River")
    private String customerName;

    @Schema(description = "电话", example = "13091783655")
    private String mobile;

    @Schema(description = "配镜总价(元)", example = "888")
    private BigDecimal price;

    @Schema(description = "镜架", example = "1000000000000000")
    private Long frameId;

    @Schema(description = "镜片", example = "1000000000000000")
    private Long lensId;

    @Schema(description = "瞳距(mm)", example = "60")
    private BigDecimal pd;

    @Schema(description = "配镜日期")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDate[] fittingDate;

    @Schema(description = "备注", example = "备注")
    private String remark;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
