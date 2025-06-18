package cn.iocoder.yudao.module.lottery.service.betodds;

import java.util.List;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo.BetOddsPageReqVO;
import cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo.BetOddsSaveReqVO;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betodds.BetOddsDO;
import jakarta.validation.Valid;

/**
 * Mark Six Bet Odds Service 接口
 *
 * @author 芋道源码
 */
public interface BetOddsService {

    /**
     * 创建Mark Six Bet Odds
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBetOdds(@Valid BetOddsSaveReqVO createReqVO);

    /**
     * 更新Mark Six Bet Odds
     *
     * @param updateReqVO 更新信息
     */
    void updateBetOdds(@Valid BetOddsSaveReqVO updateReqVO);

    /**
     * 删除Mark Six Bet Odds
     *
     * @param id 编号
     */
    void deleteBetOdds(Long id);

    /**
     * 批量删除Mark Six Bet Odds
     *
     * @param ids 编号
     */
    void deleteBetOddsListByIds(List<Long> ids);

    /**
     * 获得Mark Six Bet Odds
     *
     * @param id 编号
     * @return Mark Six Bet Odds
     */
    BetOddsDO getBetOdds(Long id);

    /**
     * 获得Mark Six Bet Odds分页
     *
     * @param pageReqVO 分页查询
     * @return Mark Six Bet Odds分页
     */
    PageResult<BetOddsDO> getBetOddsPage(BetOddsPageReqVO pageReqVO);

}
