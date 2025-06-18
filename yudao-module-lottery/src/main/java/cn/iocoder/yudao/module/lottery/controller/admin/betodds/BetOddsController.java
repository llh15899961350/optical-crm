package cn.iocoder.yudao.module.lottery.controller.admin.betodds;

import org.springframework.web.bind.annotation.*;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.constraints.*;
import jakarta.validation.*;
import jakarta.servlet.http.*;
import java.util.*;
import java.io.IOException;

import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;

import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;

import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.*;

import cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo.*;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betodds.BetOddsDO;
import cn.iocoder.yudao.module.lottery.service.betodds.BetOddsService;

@Tag(name = "管理后台 - Mark Six Bet Odds")
@RestController
@RequestMapping("/lottery/bet-odds")
@Validated
public class BetOddsController {

    @Resource
    private BetOddsService betOddsService;

    @PostMapping("/create")
    @Operation(summary = "创建Mark Six Bet Odds")
    @PreAuthorize("@ss.hasPermission('lottery:bet-odds:create')")
    public CommonResult<Long> createBetOdds(@Valid @RequestBody BetOddsSaveReqVO createReqVO) {
        return success(betOddsService.createBetOdds(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新Mark Six Bet Odds")
    @PreAuthorize("@ss.hasPermission('lottery:bet-odds:update')")
    public CommonResult<Boolean> updateBetOdds(@Valid @RequestBody BetOddsSaveReqVO updateReqVO) {
        betOddsService.updateBetOdds(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除Mark Six Bet Odds")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('lottery:bet-odds:delete')")
    public CommonResult<Boolean> deleteBetOdds(@RequestParam("id") Long id) {
        betOddsService.deleteBetOdds(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除Mark Six Bet Odds")
                @PreAuthorize("@ss.hasPermission('lottery:bet-odds:delete')")
    public CommonResult<Boolean> deleteBetOddsList(@RequestParam("ids") List<Long> ids) {
        betOddsService.deleteBetOddsListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得Mark Six Bet Odds")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('lottery:bet-odds:query')")
    public CommonResult<BetOddsRespVO> getBetOdds(@RequestParam("id") Long id) {
        BetOddsDO betOdds = betOddsService.getBetOdds(id);
        return success(BeanUtils.toBean(betOdds, BetOddsRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得Mark Six Bet Odds分页")
    @PreAuthorize("@ss.hasPermission('lottery:bet-odds:query')")
    public CommonResult<PageResult<BetOddsRespVO>> getBetOddsPage(@Valid BetOddsPageReqVO pageReqVO) {
        PageResult<BetOddsDO> pageResult = betOddsService.getBetOddsPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BetOddsRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出Mark Six Bet Odds Excel")
    @PreAuthorize("@ss.hasPermission('lottery:bet-odds:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBetOddsExcel(@Valid BetOddsPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BetOddsDO> list = betOddsService.getBetOddsPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "Mark Six Bet Odds.xls", "数据", BetOddsRespVO.class,
                        BeanUtils.toBean(list, BetOddsRespVO.class));
    }

}