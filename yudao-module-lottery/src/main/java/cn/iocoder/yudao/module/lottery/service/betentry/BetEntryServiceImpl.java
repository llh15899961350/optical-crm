package cn.iocoder.yudao.module.lottery.service.betentry;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.lottery.enums.ErrorCodeConstants.BET_ENTRY_NOT_EXISTS;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntryPageReqVO;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntrySaveReqVO;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betentry.BetEntryDO;
import cn.iocoder.yudao.module.lottery.dal.mysql.betentry.BetEntryMapper;
import jakarta.annotation.Resource;

/**
 * 投注条目 Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class BetEntryServiceImpl implements BetEntryService {

    @Resource
    private BetEntryMapper betEntryMapper;

    @Override
    public Long createBetEntry(BetEntrySaveReqVO createReqVO) {
        // 插入
        BetEntryDO betEntry = BeanUtils.toBean(createReqVO, BetEntryDO.class);
        betEntryMapper.insert(betEntry);
        // 返回
        return betEntry.getId();
    }

    @Override
    public void updateBetEntry(BetEntrySaveReqVO updateReqVO) {
        // 校验存在
        validateBetEntryExists(updateReqVO.getId());
        // 更新
        BetEntryDO updateObj = BeanUtils.toBean(updateReqVO, BetEntryDO.class);
        betEntryMapper.updateById(updateObj);
    }

    @Override
    public void deleteBetEntry(Long id) {
        // 校验存在
        validateBetEntryExists(id);
        // 删除
        betEntryMapper.deleteById(id);
    }

    @Override
    public void deleteBetEntryListByIds(List<Long> ids) {
        // 校验存在
        validateBetEntryExists(ids);
        // 删除
        betEntryMapper.deleteByIds(ids);
    }

    private void validateBetEntryExists(List<Long> ids) {
        List<BetEntryDO> list = betEntryMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(BET_ENTRY_NOT_EXISTS);
        }
    }

    private void validateBetEntryExists(Long id) {
        if (betEntryMapper.selectById(id) == null) {
            throw exception(BET_ENTRY_NOT_EXISTS);
        }
    }

    @Override
    public BetEntryDO getBetEntry(Long id) {
        return betEntryMapper.selectById(id);
    }

    @Override
    public PageResult<BetEntryDO> getBetEntryPage(BetEntryPageReqVO pageReqVO) {
        return betEntryMapper.selectPage(pageReqVO);
    }

}
