package cn.iocoder.yudao.module.optical.controller.admin.fitting.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import com.fasterxml.jackson.annotation.JsonFormat;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 配镜信息 Response VO")
@Data
@ExcelIgnoreUnannotated
public class FittingRespVO {

    @Schema(description = "配镜编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24414")
    @ExcelProperty("配镜编号")
    private Long id;

    @Schema(description = "顾客编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "24414")
    @ExcelProperty("顾客编号")
    private Long customerId;

    @Schema(description = "顾客姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "River")
    @ExcelProperty("顾客姓名")
    private String customerName;

    @Schema(description = "电话", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "13091783655")
    @ExcelProperty("电话")
    private String mobile;

    @Schema(description = "镜架", requiredMode = Schema.RequiredMode.REQUIRED, example = "2490")
    @ExcelProperty(value = "镜架", converter = DictConvert.class)
    @DictFormat("optical_frame_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long frameId;

    @Schema(description = "镜片", requiredMode = Schema.RequiredMode.REQUIRED, example = "30935")
    @ExcelProperty(value = "镜片", converter = DictConvert.class)
    @DictFormat("optical_lens_type") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private Long lensId;

    @Schema(description = "右眼S球镜(D)", requiredMode = Schema.RequiredMode.REQUIRED, example = "0.25")
    @ExcelProperty("右眼S球镜(D)")
    private BigDecimal rightSph;

    @Schema(description = "右眼C柱镜(DC)", example = "-0.25")
    @ExcelProperty("右眼C柱镜(DC)")
    private BigDecimal rightCyl;

    @Schema(description = "右眼A轴位(1-180)", example = "96")
    @ExcelProperty("右眼A轴位(1-180)")
    private BigDecimal rightAxis;

    @Schema(description = "右眼加光平均值(ADD)", example = "-1.00")
    @ExcelProperty("右眼加光平均值(ADD)")
    private BigDecimal rightAdd;

    @Schema(description = "左眼S球镜(D)", requiredMode = Schema.RequiredMode.REQUIRED, example = "0.25")
    @ExcelProperty("左眼S球镜(D)")
    private BigDecimal leftSph;

    @Schema(description = "左眼C柱镜(DC)", example = "-0.25")
    @ExcelProperty("左眼C柱镜(DC)")
    private BigDecimal leftCyl;

    @Schema(description = "左眼A轴位(1-180)", example = "96")
    @ExcelProperty("左眼A轴位(1-180)")
    private BigDecimal leftAxis;

    @Schema(description = "左眼加光平均值(ADD)", example = "2.75")
    @ExcelProperty("左眼加光平均值(ADD)")
    private BigDecimal leftAdd;

    @Schema(description = "瞳距(mm)", requiredMode = Schema.RequiredMode.REQUIRED, example = "60")
    @ExcelProperty("瞳距(mm)")
    private BigDecimal pd;

    @Schema(description = "配镜总价(元)", requiredMode = Schema.RequiredMode.REQUIRED, example = "888")
    @ExcelProperty("配镜总价(元)")
    private BigDecimal price;

    @Schema(description = "配镜日期", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("配镜日期")
    @JsonFormat(pattern = FORMAT_YEAR_MONTH_DAY)
    private LocalDate fittingDate;

    @Schema(description = "备注", example = "备注")
    @ExcelProperty("备注")
    private String remark;

    @Schema(description = "配镜图片URL", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String imageUrl;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;
}
