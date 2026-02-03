package cn.iocoder.yudao.module.optical.service.fitting;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.optical.enums.ErrorCodeConstants.FITTING_NOT_EXISTS;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_CUSTOMER_KEY_NAME;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_CREATE_SUB_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_CREATE_SUCCESS;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_DELETE_SUB_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_DELETE_SUCCESS;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_KEY_NAME;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_UPDATE_SUB_TYPE;
import static cn.iocoder.yudao.module.optical.enums.LogRecordConstants.OPTICAL_FITTING_UPDATE_SUCCESS;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;
import com.google.common.annotations.VisibleForTesting;
import com.mzt.logapi.context.LogRecordContext;
import com.mzt.logapi.service.impl.DiffParseFunction;
import com.mzt.logapi.starter.annotation.LogRecord;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingRespVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingSaveReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.customer.CustomerDO;
import cn.iocoder.yudao.module.optical.dal.dataobject.fitting.FittingDO;
import cn.iocoder.yudao.module.optical.dal.mysql.fitting.FittingMapper;
import cn.iocoder.yudao.module.optical.service.customer.CustomerService;
import jakarta.annotation.Resource;

/**
 * 配镜信息 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class FittingServiceImpl implements FittingService {

    private static final BigDecimal DEFAULT_PRICE_VALUE = new BigDecimal(0);

    @Resource
    private FittingMapper fittingMapper;

    @Resource
    private CustomerService customerService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = OPTICAL_FITTING_TYPE, subType = OPTICAL_FITTING_CREATE_SUB_TYPE,
            bizNo = "{{#fitting.id}}", success = OPTICAL_FITTING_CREATE_SUCCESS)
    public Long createFitting(FittingSaveReqVO createReqVO) {

        Long customerId = createReqVO.getCustomerId();

        BigDecimal finalPoints = getFinalPoints(createReqVO.getPrice(), DEFAULT_PRICE_VALUE);

        // 更新顾客积分
        CustomerDO customer = updateCustomerPointsByPrice(customerId, finalPoints);

        // 插入
        FittingDO fitting = BeanUtils.toBean(createReqVO, FittingDO.class);
        fittingMapper.insert(fitting);

        // 3. 记录操作日志上下文
        LogRecordContext.putVariable(OPTICAL_CUSTOMER_KEY_NAME, customer);
        LogRecordContext.putVariable(OPTICAL_FITTING_KEY_NAME, fitting);
        // 返回
        return fitting.getId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = OPTICAL_FITTING_TYPE, subType = OPTICAL_FITTING_UPDATE_SUB_TYPE,
            bizNo = "{{#updateReqVO.id}}", success = OPTICAL_FITTING_UPDATE_SUCCESS)
    public void updateFitting(FittingSaveReqVO updateReqVO) {
        // 校验存在
        FittingDO latestFitting = validateFittingExists(updateReqVO.getId());
        // 获取上次更新的顾客ID
        Long latestCustomerId = latestFitting.getCustomerId();
        // 获取当前更新时的顾客ID
        Long currentCustomerId = updateReqVO.getCustomerId();

        // 获取上次更新时候的配镜价格
        BigDecimal latestPrice = latestFitting.getPrice();
        // 获取当前配镜价格
        BigDecimal currentPrice = updateReqVO.getPrice();

        BigDecimal finalPoints = null;

        if (Objects.equals(latestCustomerId, currentCustomerId)) {
            finalPoints = getFinalPoints(currentPrice, latestPrice);
        } else {
            // 获取扣除上次更新时的顾客积分
            finalPoints = getFinalPoints(DEFAULT_PRICE_VALUE, latestPrice);
            // 更新上次更新时顾客积分
            updateCustomerPointsByPrice(latestCustomerId, finalPoints);

            finalPoints = getFinalPoints(currentPrice, DEFAULT_PRICE_VALUE);

        }

        // 更新当前顾客积分
        updateCustomerPointsByPrice(currentCustomerId, finalPoints);

        // 更新
        FittingDO updateObj = BeanUtils.toBean(updateReqVO, FittingDO.class);
        fittingMapper.updateById(updateObj);

        LogRecordContext.putVariable(DiffParseFunction.OLD_OBJECT,
                BeanUtils.toBean(latestFitting, FittingSaveReqVO.class));
        LogRecordContext.putVariable("id", updateReqVO.getId());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    @LogRecord(type = OPTICAL_FITTING_TYPE, subType = OPTICAL_FITTING_DELETE_SUB_TYPE,
            bizNo = "{{#id}}", success = OPTICAL_FITTING_DELETE_SUCCESS)
    public void deleteFitting(Long id) {
        // 校验存在
        FittingDO oldFitting = validateFittingExists(id);

        // 获取上次更新前的配镜价格
        BigDecimal latestPrice = oldFitting.getPrice();
        // 获取当前配镜价格
        final BigDecimal currentPrice = DEFAULT_PRICE_VALUE;

        BigDecimal finalPrice = getFinalPoints(currentPrice, latestPrice);

        // 更新顾客积分
        updateCustomerPointsByPrice(oldFitting.getCustomerId(), finalPrice);

        // 删除
        fittingMapper.deleteById(id);

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteFittingListByIds(List<Long> ids) {
        // 校验存在
        validateFittingExists(ids);
        // 删除
        fittingMapper.deleteByIds(ids);
    }

    @Override
    public FittingDO getFitting(Long id) {
        return fittingMapper.selectById(id);
    }

    @Override
    public PageResult<FittingRespVO> getFittingPage(FittingPageReqVO pageReqVO) {
        return fittingMapper.selectPage(pageReqVO);
    }

    @VisibleForTesting
    private CustomerDO updateCustomerPointsByPrice(Long customerId, BigDecimal price) {
        CustomerDO customer = customerService.getCustomer(customerId);

        if (customer == null || price == null) {
            return null;
        }

        // 获取用户当前积分
        BigDecimal currentPoints = customer.getPoints();

        // 统一保留两位小数（避免精度不一致）
        BigDecimal normalizedCurrentPoints = currentPoints.setScale(2, RoundingMode.HALF_UP);
        BigDecimal normalizedPrice = price.setScale(2, RoundingMode.HALF_UP);

        // 用户当前积分 + 配镜价格 = 最终积分
        BigDecimal finalPoints = normalizedCurrentPoints.add(normalizedPrice);
        // 更新积分
        customerService.updateCustomerPoints(customerId, finalPoints);
        customer.setPoints(finalPoints);
        return customer;
    }

    private void validateFittingExists(List<Long> ids) {
        List<FittingDO> list = fittingMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(FITTING_NOT_EXISTS);
        }
    }

    private FittingDO validateFittingExists(Long id) {
        FittingDO selectById = fittingMapper.selectById(id);
        if (selectById == null) {
            throw exception(FITTING_NOT_EXISTS);
        } else {
            return selectById;
        }
    }

    /**
     * 通过当前价格&上一次价格获取最终积分
     * 
     * @param currentPrice 当前价格
     * @param latestPrice 上一次价格
     * @return 最终积分
     */
    @VisibleForTesting
    private BigDecimal getFinalPoints(BigDecimal currentPrice, BigDecimal latestPrice) {
        if (Objects.nonNull(latestPrice) && Objects.nonNull(currentPrice)) {

            // 统一保留两位小数（避免精度不一致）
            BigDecimal normalizedCurrentPoints = currentPrice.setScale(2, RoundingMode.HALF_UP);
            BigDecimal normalizedLatestPoints = latestPrice.setScale(2, RoundingMode.HALF_UP);
            return normalizedCurrentPoints.subtract(normalizedLatestPoints);

        }
        return latestPrice;
    }

}
