package cn.iocoder.yudao.module.optical.service.customer;

import java.math.BigDecimal;
import java.util.List;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerSaveReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.customer.CustomerDO;
import jakarta.validation.Valid;

/**
 * 眼镜门店-顾客信息 Service 接口
 *
 * @author 芋道源码
 */
public interface CustomerService {

    /**
     * 创建眼镜门店-顾客信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createCustomer(@Valid CustomerSaveReqVO createReqVO);

    /**
     * 更新眼镜门店-顾客信息
     *
     * @param updateReqVO 更新信息
     */
    void updateCustomer(@Valid CustomerSaveReqVO updateReqVO);

    /**
     * 更新眼镜门店-顾客状态信息
     * 
     * @param customerId 顾客ID
     * @param status 状态
     */
    void updateCustomerStatus(Long customerId, Integer status);

    /**
     * 更新眼镜门店-顾客积分
     * 
     * @param customerId 顾客ID
     * @param points 积分
     */
    void updateCustomerPoints(Long customerId, BigDecimal points);

    /**
     * 删除眼镜门店-顾客信息
     *
     * @param id 编号
     */
    void deleteCustomer(Long id);

    /**
     * 批量删除眼镜门店-顾客信息
     *
     * @param ids 编号
     */
    void deleteCustomerListByIds(List<Long> ids);

    /**
     * 获得眼镜门店-顾客信息
     *
     * @param id 编号
     * @return 眼镜门店-顾客信息
     */
    CustomerDO getCustomer(Long id);

    /**
     * 获得眼镜门店-顾客信息分页
     *
     * @param pageReqVO 分页查询
     * @return 眼镜门店-顾客信息分页
     */
    PageResult<CustomerDO> getCustomerPage(CustomerPageReqVO pageReqVO);

    /**
     * 获得指定状态的顾客列表
     *
     * @param status 状态
     * @return 顾客列表
     */
    List<CustomerDO> getCustomerListByStatus(Integer status);

}
