package cn.iocoder.yudao.module.lottery.service.betodds;

import static cn.iocoder.yudao.framework.common.exception.util.ServiceExceptionUtil.exception;
import static cn.iocoder.yudao.module.lottery.enums.ErrorCodeConstants.BET_ODDS_NOT_EXISTS;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;
import cn.hutool.core.collection.CollUtil;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.common.util.object.BeanUtils;
import cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo.BetOddsPageReqVO;
import cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo.BetOddsSaveReqVO;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betodds.BetOddsDO;
import cn.iocoder.yudao.module.lottery.dal.mysql.betodds.BetOddsMapper;
import jakarta.annotation.Resource;

/**
 * Mark Six Bet Odds Service 实现类
 *
 * @author 芋道源码
 */
@Service
@Validated
public class BetOddsServiceImpl implements BetOddsService {

    @Resource
    private BetOddsMapper betOddsMapper;

    @Override
    public Long createBetOdds(BetOddsSaveReqVO createReqVO) {
        // 插入
        BetOddsDO betOdds = BeanUtils.toBean(createReqVO, BetOddsDO.class);
        betOddsMapper.insert(betOdds);
        // 返回
        return betOdds.getId();
    }

    @Override
    public void updateBetOdds(BetOddsSaveReqVO updateReqVO) {
        // 校验存在
        validateBetOddsExists(updateReqVO.getId());
        // 更新
        BetOddsDO updateObj = BeanUtils.toBean(updateReqVO, BetOddsDO.class);
        betOddsMapper.updateById(updateObj);
    }

    @Override
    public void deleteBetOdds(Long id) {
        // 校验存在
        validateBetOddsExists(id);
        // 删除
        betOddsMapper.deleteById(id);
    }

    @Override
    public void deleteBetOddsListByIds(List<Long> ids) {
        // 校验存在
        validateBetOddsExists(ids);
        // 删除
        betOddsMapper.deleteByIds(ids);
    }

    private void validateBetOddsExists(List<Long> ids) {
        List<BetOddsDO> list = betOddsMapper.selectByIds(ids);
        if (CollUtil.isEmpty(list) || list.size() != ids.size()) {
            throw exception(BET_ODDS_NOT_EXISTS);
        }
    }

    private void validateBetOddsExists(Long id) {
        if (betOddsMapper.selectById(id) == null) {
            throw exception(BET_ODDS_NOT_EXISTS);
        }
    }

    @Override
    public BetOddsDO getBetOdds(Long id) {
        return betOddsMapper.selectById(id);
    }

    @Override
    public PageResult<BetOddsDO> getBetOddsPage(BetOddsPageReqVO pageReqVO) {
        return betOddsMapper.selectPage(pageReqVO);
    }

}
