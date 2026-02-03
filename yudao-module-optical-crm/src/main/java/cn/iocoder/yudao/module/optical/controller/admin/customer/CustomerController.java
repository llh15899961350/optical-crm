package cn.iocoder.yudao.module.optical.controller.admin.customer;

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
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.CommonResult;
import cn.iocoder.yudao.framework.common.pojo.PageParam;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.excel.core.util.ExcelUtils;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerRespVO;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerSaveReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerSimpleRespVO;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerUpdateStatusReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.customer.CustomerDO;
import cn.iocoder.yudao.module.optical.service.customer.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Tag(name = "管理后台 - 眼镜门店-顾客信息")
@RestController
@RequestMapping("/optical/customer")
@Validated
public class CustomerController {

    @Resource
    private CustomerService customerService;

    @PostMapping("/create")
    @Operation(summary = "创建眼镜门店-顾客信息")
    @PreAuthorize("@ss.hasPermission('optical:customer:create')")
    public CommonResult<Long> createCustomer(@Valid @RequestBody CustomerSaveReqVO createReqVO) {
        return success(customerService.createCustomer(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新眼镜门店-顾客信息")
    @PreAuthorize("@ss.hasPermission('optical:customer:update')")
    public CommonResult<Boolean> updateCustomer(@Valid @RequestBody CustomerSaveReqVO updateReqVO) {
        customerService.updateCustomer(updateReqVO);
        return success(true);
    }

    @PutMapping("/update-status")
    @Operation(summary = "修改顾客状态")
    @PreAuthorize("@ss.hasPermission('optical:customer:update')")
    public CommonResult<Boolean> updateCustomerStatus(
            @Valid @RequestBody CustomerUpdateStatusReqVO reqVO) {
        customerService.updateCustomerStatus(reqVO.getId(), reqVO.getStatus());
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除眼镜门店-顾客信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('optical:customer:delete')")
    public CommonResult<Boolean> deleteCustomer(@RequestParam("id") Long id) {
        customerService.deleteCustomer(id);
        return success(true);
    }

    @DeleteMapping("/delete-list")
    @Parameter(name = "ids", description = "编号", required = true)
    @Operation(summary = "批量删除眼镜门店-顾客信息")
    @PreAuthorize("@ss.hasPermission('optical:customer:delete')")
    public CommonResult<Boolean> deleteCustomerList(@RequestParam("ids") List<Long> ids) {
        customerService.deleteCustomerListByIds(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得眼镜门店-顾客信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('optical:customer:query')")
    public CommonResult<CustomerRespVO> getCustomer(@RequestParam("id") Long id) {
        CustomerDO customer = customerService.getCustomer(id);
        return success(BeanUtils.toBean(customer, CustomerRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得眼镜门店-顾客信息分页")
    @PreAuthorize("@ss.hasPermission('optical:customer:query')")
    public CommonResult<PageResult<CustomerRespVO>> getCustomerPage(
            @Valid CustomerPageReqVO pageReqVO) {
        PageResult<CustomerDO> pageResult = customerService.getCustomerPage(pageReqVO);

        return success(BeanUtils.toBean(pageResult, CustomerRespVO.class));
    }

    @GetMapping({"/list-all-simple", "/simple-list"})
    @Operation(summary = "获取顾客精简信息列表", description = "只包含被开启的顾客，主要用于前端的下拉选项")
    public CommonResult<List<CustomerSimpleRespVO>> getSimpleCustomerList() {
        List<CustomerDO> list = customerService
                .getCustomerListByStatus(CommonStatusEnum.ENABLE.getStatus());

        return success(BeanUtils.toBean(list, CustomerSimpleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出眼镜门店-顾客信息 Excel")
    @PreAuthorize("@ss.hasPermission('optical:customer:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCustomerExcel(@Valid CustomerPageReqVO pageReqVO,
            HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CustomerDO> list = customerService.getCustomerPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "眼镜门店-顾客信息.xls", "数据", CustomerRespVO.class,
                BeanUtils.toBean(list, CustomerRespVO.class));
    }

}
