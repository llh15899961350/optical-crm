package cn.iocoder.yudao.module.lottery.controller.admin;

import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;

@Tag(name = "管理后台 - 彩票")
@RestController
@RequestMapping("/mark-six/lottery-results")
@Validated
public class LotteryResultController {

    @Operation(summary = "获得开奖结果档案")
    @PermitAll
    @GetMapping
    public CommonResult<String> get() {
        return success("true");
    }
}
