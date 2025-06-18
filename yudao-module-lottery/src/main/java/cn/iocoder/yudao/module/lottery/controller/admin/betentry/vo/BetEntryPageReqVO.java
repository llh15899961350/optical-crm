package cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - 投注条目分页 Request VO")
@Data
public class BetEntryPageReqVO extends PageParam {

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

    @Schema(description = "投注条目的值")
    private String value;

    @Schema(description = "地区", example = "344")
    private String region;

    @Schema(description = "颜色", example = "1")
    private String color;

    @Schema(description = "类型", example = "2")
    private String type;

    @Schema(description = "排序顺序")
    private Integer sortOrder;

}
