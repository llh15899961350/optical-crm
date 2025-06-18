package cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - 投注条目新增/修改 Request VO")
@Data
public class BetEntrySaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "投注条目的值", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "投注条目的值不能为空")
    private String value;

    @Schema(description = "地区", requiredMode = Schema.RequiredMode.REQUIRED, example = "344")
    @NotEmpty(message = "地区不能为空")
    private String region;

    @Schema(description = "颜色", example = "1")
    private String color;

    @Schema(description = "类型", requiredMode = Schema.RequiredMode.REQUIRED, example = "2")
    @NotEmpty(message = "类型不能为空")
    private String type;

    @Schema(description = "排序顺序", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "排序顺序不能为空")
    private Integer sortOrder;

}
