package cn.iocoder.yudao.module.lottery.controller.admin.betentry;

import static cn.iocoder.yudao.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static cn.iocoder.yudao.framework.common.pojo.CommonResult.success;
import java.io.IOException;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import cn.iocoder.yudao.framework.apilog.core.annotation.ApiAccessLog;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntryPageReqVO;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntryRespVO;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntrySaveReqVO;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betentry.BetEntryDO;
import cn.iocoder.yudao.module.lottery.service.betentry.BetEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Tag(name = "管理后台 - 投注条目")
@RestController
@RequestMapping("/lottery/bet-entry")
@Validated
public class BetEntryController {

    @Resource
    private BetEntryService betEntryService;

    @PostMapping("/create")
    @Operation(summary = "创建投注条目")
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:create')")
    public CommonResult<Long> createBetEntry(@Valid @RequestBody BetEntrySaveReqVO createReqVO) {
        return success(betEntryService.createBetEntry(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新投注条目")
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:update')")
    public CommonResult<Boolean> updateBetEntry(@Valid @RequestBody BetEntrySaveReqVO updateReqVO) {
        betEntryService.updateBetEntry(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除投注条目")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:delete')")
    public CommonResult<Boolean> deleteBetEntry(@RequestParam("id") Long id) {
        betEntryService.deleteBetEntry(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除投注条目")
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:delete')")
    public CommonResult<Boolean> deleteBetEntryList(@RequestParam("ids") List<Long> ids) {
        betEntryService.deleteBetEntryListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得投注条目")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:query')")
    public CommonResult<BetEntryRespVO> getBetEntry(@RequestParam("id") Long id) {
        BetEntryDO betEntry = betEntryService.getBetEntry(id);
        return success(BeanUtils.toBean(betEntry, BetEntryRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得投注条目分页")
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:query')")
    public CommonResult<PageResult<BetEntryRespVO>> getBetEntryPage(
            @Valid BetEntryPageReqVO pageReqVO) {
        PageResult<BetEntryDO> pageResult = betEntryService.getBetEntryPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, BetEntryRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出投注条目 Excel")
    @PreAuthorize("@ss.hasPermission('lottery:bet-entry:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportBetEntryExcel(@Valid BetEntryPageReqVO pageReqVO,
            HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<BetEntryDO> list = betEntryService.getBetEntryPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "投注条目.xls", "数据", BetEntryRespVO.class,
                BeanUtils.toBean(list, BetEntryRespVO.class));
    }

}
