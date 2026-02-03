package cn.iocoder.yudao.module.optical.controller.admin.customer.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "管理后台 - 眼镜门店-顾客精简信息 Response VO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerSimpleRespVO {

    @Schema(description = "顾客编号", requiredMode = Schema.RequiredMode.REQUIRED, example = "1024")
    private Long id;

    @Schema(description = "顾客姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "芋道")
    private String name;

    @Schema(description = "顾客电话", requiredMode = Schema.RequiredMode.REQUIRED,
            example = "18219837260")
    private String mobile;
}
