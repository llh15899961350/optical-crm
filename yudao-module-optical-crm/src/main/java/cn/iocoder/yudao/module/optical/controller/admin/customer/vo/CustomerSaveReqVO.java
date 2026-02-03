package cn.iocoder.yudao.module.optical.controller.admin.customer.vo;

import java.math.BigDecimal;
import com.mzt.logapi.starter.annotation.DiffLogField;
import cn.iocoder.yudao.framework.common.validation.Mobile;
import cn.iocoder.yudao.module.system.framework.operatelog.core.AreaParseFunction;
import cn.iocoder.yudao.module.system.framework.operatelog.core.SexParseFunction;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Schema(description = "管理后台 - 眼镜门店-顾客信息新增/修改 Request VO")
@Data
public class CustomerSaveReqVO {

    @Schema(description = "主键ID", requiredMode = Schema.RequiredMode.REQUIRED, example = "1441")
    private Long id;

    @Schema(description = "顾客姓名", requiredMode = Schema.RequiredMode.REQUIRED, example = "张三")
    @NotEmpty(message = "顾客姓名不能为空")
    @Size(max = 50, message = "用户昵称长度不能超过50个字符")
    @DiffLogField(name = "顾客姓名")
    private String name;

    @Schema(description = "用户性别")
    @DiffLogField(name = "用户性别", function = SexParseFunction.NAME)
    private Integer sex;

    @Schema(description = "年龄")
    @Min(value = 1, message = "年龄必须大于 0")
    @Max(value = 80, message = "年龄不能大于80")
    @DiffLogField(name = "年龄")
    private Integer age;

    @Schema(description = "手机号码", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "手机号码不能为空")
    @Mobile
    @DiffLogField(name = "手机号码")
    private String mobile;

    @Schema(description = "当前积分")
    @PositiveOrZero(message = "积分必须是大于等于0")
    @DiffLogField(name = "当前积分")
    private BigDecimal points;

    @Schema(description = "省市区", example = "10086")
    @NotNull(message = "省市区不能为空")
    @DiffLogField(name = "省市区", function = AreaParseFunction.NAME)
    private Integer areaId;

    @Schema(description = "联系地址")
    @NotBlank(message = "联系地址不能为空")
    @DiffLogField(name = "联系地址")
    private String address;

}
