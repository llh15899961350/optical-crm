package cn.iocoder.yudao.module.optical.controller.admin.fitting;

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
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingRespVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingSaveReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.fitting.FittingDO;
import cn.iocoder.yudao.module.optical.service.fitting.FittingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Tag(name = "管理后台 - 配镜信息")
@RestController
@RequestMapping("/optical/fitting")
@Validated
public class FittingController {

    @Resource
    private FittingService fittingService;

    @PostMapping("/create")
    @Operation(summary = "创建配镜信息")
    @PreAuthorize("@ss.hasPermission('optical:fitting:create')")
    public CommonResult<Long> createFitting(@Valid @RequestBody FittingSaveReqVO createReqVO) {
        return success(fittingService.createFitting(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新配镜信息")
    @PreAuthorize("@ss.hasPermission('optical:fitting:update')")
    public CommonResult<Boolean> updateFitting(@Valid @RequestBody FittingSaveReqVO updateReqVO) {
        fittingService.updateFitting(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除配镜信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('optical:fitting:delete')")
    public CommonResult<Boolean> deleteFitting(@RequestParam("id") Long id) {
        fittingService.deleteFitting(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除配镜信息")
    @PreAuthorize("@ss.hasPermission('optical:fitting:delete')")
    public CommonResult<Boolean> deleteFittingList(@RequestParam("ids") List<Long> ids) {
        fittingService.deleteFittingListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得配镜信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('optical:fitting:query')")
    public CommonResult<FittingRespVO> getFitting(@RequestParam("id") Long id) {
        FittingDO fitting = fittingService.getFitting(id);
        return success(BeanUtils.toBean(fitting, FittingRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得配镜信息分页")
    @PreAuthorize("@ss.hasPermission('optical:fitting:query')")
    public CommonResult<PageResult<FittingRespVO>> getFittingPage(
            @Valid FittingPageReqVO pageReqVO) {
        return success(fittingService.getFittingPage(pageReqVO));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出配镜信息 Excel")
    @PreAuthorize("@ss.hasPermission('optical:fitting:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportFittingExcel(@Valid FittingPageReqVO pageReqVO, HttpServletResponse response)
            throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        // 导出 Excel
        ExcelUtils.write(response, "配镜信息.xls", "数据", FittingRespVO.class,
                // BeanUtils.toBean(list, FittingRespVO.class)
                fittingService.getFittingPage(pageReqVO).getList());
    }

}
