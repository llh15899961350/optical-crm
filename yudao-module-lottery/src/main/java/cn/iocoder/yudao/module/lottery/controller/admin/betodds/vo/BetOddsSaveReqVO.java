package cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Schema(description = "管理后台 - Mark Six Bet Odds新增/修改 Request VO")
@Data
public class BetOddsSaveReqVO {

    @Schema(description = "主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "17297")
    private Long id;

    @Schema(description = "方案主键", requiredMode = Schema.RequiredMode.REQUIRED, example = "19735")
    @NotNull(message = "方案主键不能为空")
    private Long planId;

    @Schema(description = "投注赔率", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "投注赔率不能为空")
    private BigDecimal odds;

}
