package cn.iocoder.yudao.module.optical.controller.admin.fitting.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import com.mzt.logapi.starter.annotation.DiffLogField;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 配镜信息新增/修改 Request VO")
@Data
public class FittingSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "24414")
    private Long id;

    @Schema(description = "顾客", requiredMode = Schema.RequiredMode.REQUIRED, example = "4122")
    @NotNull(message = "顾客不能为空")
    @DiffLogField(name = "顾客")
    private Long customerId;

    @Schema(description = "镜架", requiredMode = Schema.RequiredMode.REQUIRED, example = "2490")
    @NotNull(message = "镜架不能为空")
    @DiffLogField(name = "镜架")
    private Long frameId;

    @Schema(description = "镜片", requiredMode = Schema.RequiredMode.REQUIRED, example = "30935")
    @NotNull(message = "镜片不能为空")
    @DiffLogField(name = "镜架")
    private Long lensId;

    @Schema(description = "右眼S球镜(D)", example = "0.25")
    private BigDecimal rightSph;

    @Schema(description = "右眼C柱镜(DC)", example = "-0.25")
    private BigDecimal rightCyl;

    @Schema(description = "右眼A轴位(1-180)", example = "96")
    private BigDecimal rightAxis;

    @Schema(description = "右眼加光平均值(ADD)", example = "-1.00")
    private BigDecimal rightAdd;

    @Schema(description = "左眼S球镜(D)", example = "0.25")
    private BigDecimal leftSph;

    @Schema(description = "左眼C柱镜(DC)", example = "-0.25")
    private BigDecimal leftCyl;

    @Schema(description = "左眼A轴位(1-180)", example = "96")
    private BigDecimal leftAxis;

    @Schema(description = "左眼加光平均值(ADD)", example = "2.75")
    private BigDecimal leftAdd;

    @Schema(description = "瞳距(mm)", requiredMode = Schema.RequiredMode.REQUIRED, example = "60")
    @NotNull(message = "瞳距(mm)不能为空")
    @DiffLogField(name = "瞳距(mm)")
    private BigDecimal pd;

    @Schema(description = "配镜总价(元)", requiredMode = Schema.RequiredMode.REQUIRED, example = "888")
    @NotNull(message = "配镜总价(元)不能为空")
    @DiffLogField(name = "配镜总价(元)")
    private BigDecimal price;

    @Schema(description = "配镜日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "配镜日期不能为空")
    // @DiffLogField(name = "配镜日期", function = "DATE") TODO:无法展示LocalDate的diff
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY) // yyyy-MM-dd
    private LocalDate fittingDate;

    /**
     * 配镜图片URL
     */
    @Schema(description = "配镜图片URL", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String imageUrl;

    @Schema(description = "备注", example = "备注")
    private String remark;

}
