package cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import com.alibaba.excel.annotation.ExcelIgnoreUnannotated;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "管理后台 - Mark Six Bet Odds Response VO")
@Data
@ExcelIgnoreUnannotated
public class BetOddsRespVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "17297")
    @ExcelProperty("主键")
    private Long id;

    @Schema(description = "方案主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19735")
    @ExcelProperty("方案主键")
    private Long planId;

    @Schema(description = "投注赔率", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("投注赔率")
    private BigDecimal odds;

    @Schema(description = "创建时间", requiredMode = Schema.RequiredMode.REQUIRED)
    @ExcelProperty("创建时间")
    private LocalDateTime createTime;

}
