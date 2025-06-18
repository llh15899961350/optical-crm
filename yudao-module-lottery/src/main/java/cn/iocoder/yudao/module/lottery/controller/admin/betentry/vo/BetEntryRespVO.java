package cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo;

import java.time.LocalDateTime;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import cn.iocoder.yudao.framework.excel.core.annotations.DictFormat;
import cn.iocoder.yudao.framework.excel.core.convert.DictConvert;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 投注条目 Response VO")
@Data
@ExcelIgnoreUnannotated
public class BetEntryRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

    @Schema(description = "投注条目的值", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("投注条目的值")
    private String value;

    @Schema(description = "地区", requiredMode = Schema.RequiredMode.REQUIRED, example = "344")
    @ExcelProperty(value = "地区", converter = DictConvert.class)
    @DictFormat("lo_region_enum") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String region;

    @Schema(description = "颜色", example = "1")
    @ExcelProperty(value = "颜色", converter = DictConvert.class)
    @DictFormat("lo_bet_entry_color_enum") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String color;

    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @ExcelProperty(value = "类型", converter = DictConvert.class)
    @DictFormat("lo_bet_entry_type_enum") // TODO 代码优化：建议设置到对应的 DictTypeConstants 枚举类中
    private String type;

    @Schema(description = "排序顺序", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("排序顺序")
    private Integer sortOrder;

}
