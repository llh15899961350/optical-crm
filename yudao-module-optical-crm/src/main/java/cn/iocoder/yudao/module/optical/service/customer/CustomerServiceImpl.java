package cn.iocoder.yudao.module.optical.service.customer;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.optical.enums.ErrorCodeConstants.CUSTOMER_MOBILE_EXISTS;
import static cn.iocoder.yudao.module.optical.enums.ErrorCodeConstants.CUSTOMER_NOT_EXISTS;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_CREATE_SUB_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_CREATE_SUCCESS;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_DELETE_SUB_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_DELETE_SUCCESS;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_KEY_NAME;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_UPDATE_SUCCESS;
import java.math.BigDecimal;
import java.util.List;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import com.google.common.annotations.VisibleForTesting;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.framework.datapermission.core.util.DataPermissionUtils;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerSaveReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.customer.CustomerDO;
import cn.iocoder.yudao.module.optical.dal.mysql.customer.CustomerMapper;
import jakarta.annotation.Resource;

/**
 * 眼镜门店-顾客信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class CustomerServiceImpl implements CustomerService {

    /**
     * 默认客户初始积分
     */
    private static final BigDecimal INITI_POINTS = new BigDecimal("0");

    @Resource
    private CustomerMapper customerMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = OPTICAL_CUSTOMER_TYPE, subType = OPTICAL_CUSTOMER_CREATE_SUB_TYPE,
            bizNo = "{{#customer.id}}", success = OPTICAL_CUSTOMER_CREATE_SUCCESS)
    public Long createCustomer(CustomerSaveReqVO createReqVO) {
        // 插入
        CustomerDO customer = BeanUtils.toBean(createReqVO, CustomerDO.class);
        // 1.2 校验正确性
        validateCustomerForCreateOrUpdate(null, createReqVO.getMobile());
        // 默认Status为开启
        customer.setStatus(CommonStatusEnum.ENABLE.getStatus());
        // 默认积分为0
        customer.setPoints(INITI_POINTS);
        customerMapper.insert(customer);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(OPTICAL_CUSTOMER_KEY_NAME, customer);
        // 返回
        return customer.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = OPTICAL_CUSTOMER_TYPE, subType = OPTICAL_CUSTOMER_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = OPTICAL_CUSTOMER_UPDATE_SUCCESS)
    public void updateCustomer(CustomerSaveReqVO updateReqVO) {
        CustomerDO oldCustomer =
                validateCustomerForCreateOrUpdate(updateReqVO.getId(), updateReqVO.getMobile()); // 更新
        CustomerDO updateObj = BeanUtils.toBean(updateReqVO, CustomerDO.class);
        // Status为old status
        updateObj.setStatus(oldCustomer.getStatus());
        // points为old points
        updateObj.setPoints(oldCustomer.getPoints());
        customerMapper.updateById(updateObj);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(oldCustomer, CustomerSaveReqVO.class));
        LogRecordContext.putVariable(OPTICAL_CUSTOMER_KEY_NAME, oldCustomer);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCustomerStatus(Long customerId, Integer status) {
        // 校验顾客存在
        validateCustomerExists(customerId);

        // 更新状态
        CustomerDO updateObj = new CustomerDO();
        updateObj.setId(customerId);
        updateObj.setStatus(status);
        customerMapper.updateById(updateObj);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCustomerPoints(Long customerId, BigDecimal points) {
        // 校验顾客存在
        validateCustomerExists(customerId);

        // 更新状态
        CustomerDO updateObj = new CustomerDO();
        updateObj.setId(customerId);
        updateObj.setPoints(points);
        customerMapper.updateById(updateObj);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = OPTICAL_CUSTOMER_TYPE, subType = OPTICAL_CUSTOMER_DELETE_SUB_TYPE,
            bizNo = "{{#id}}", success = OPTICAL_CUSTOMER_DELETE_SUCCESS)
    public void deleteCustomer(Long id) {
        // 校验存在
        CustomerDO customer = validateCustomerExists(id);
        // 删除
        customerMapper.deleteById(id);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(OPTICAL_CUSTOMER_KEY_NAME, customer);
    }

    @Override
    public void deleteCustomerListByIds(List<Long> ids) {
        // 校验存在
        validateCustomerExists(ids);
        // 删除
        customerMapper.deleteByIds(ids);
    }

    @Override
    public CustomerDO getCustomer(Long id) {
        return customerMapper.selectById(id);
    }

    @Override
    public PageResult<CustomerDO> getCustomerPage(CustomerPageReqVO pageReqVO) {

        return customerMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CustomerDO> getCustomerListByStatus(Integer status) {
        return customerMapper.selectListByStatus(status);
    }

    private void validateCustomerExists(List<Long> ids) {
        List<CustomerDO> list = customerMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
    }

    private CustomerDO validateCustomerForCreateOrUpdate(Long id, String mobile) {

        return DataPermissionUtils.executeIgnore(() -> {

            CustomerDO customer = validateCustomerExists(id);
            // 校验手机号唯一
            validateMobileUnique(id, mobile);
            return customer;
        });


    }

    @VisibleForTesting
    private CustomerDO validateCustomerExists(Long id) {
        if (id == null) {
            return null;
        }
        CustomerDO customer = customerMapper.selectById(id);
        if (customer == null) {
            throw exception(CUSTOMER_NOT_EXISTS);
        }
        return customer;
    }

    @VisibleForTesting
    private void validateMobileUnique(Long id, String mobile) {
        if (StringUtils.isBlank(mobile)) {
            return;
        }

        CustomerDO customer = customerMapper.selectByMobile(mobile);

        if (customer == null) {
            return;
        }
        // 如果 id 为空，说明不用比较是否为相同 id 的用户
        if (id == null) {
            throw exception(CUSTOMER_MOBILE_EXISTS, mobile);
        }
        if (!customer.getId().equals(id)) {
            throw exception(CUSTOMER_MOBILE_EXISTS, mobile);
        }
    }

}
