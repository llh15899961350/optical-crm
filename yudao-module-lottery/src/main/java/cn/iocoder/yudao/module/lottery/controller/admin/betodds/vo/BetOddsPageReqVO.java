package cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo;

import static cn.iocoder.yudao.framework.common.util.date.DateUtils.FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - Mark Six Bet Odds分页 Request VO")
@Data
public class BetOddsPageReqVO extends PageParam {

    @Schema(description = "方案主键", example = "19735")
    private Long planId;

    @Schema(description = "投注赔率")
    private BigDecimal odds;

    @Schema(description = "创建时间")
    @DateTimeFormat(pattern = FORMAT_YEAR_MONTH_DAY_HOUR_MINUTE_SECOND)
    private LocalDateTime[] createTime;

}
