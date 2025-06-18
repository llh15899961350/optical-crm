package cn.iocoder.yudao.module.lottery.service.betentry;

import java.util.List;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntryPageReqVO;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntrySaveReqVO;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betentry.BetEntryDO;
import jakarta.validation.Valid;

/**
 * 投注条目 Service 接口
 *
 * @author 芋道源码
 */
public interface BetEntryService {

    /**
     * 创建投注条目
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createBetEntry(@Valid BetEntrySaveReqVO createReqVO);

    /**
     * 更新投注条目
     *
     * @param updateReqVO 更新信息
     */
    void updateBetEntry(@Valid BetEntrySaveReqVO updateReqVO);

    /**
     * 删除投注条目
     *
     * @param id 编号
     */
    void deleteBetEntry(Long id);

    /**
     * 批量删除投注条目
     *
     * @param ids 编号
     */
    void deleteBetEntryListByIds(List<Long> ids);

    /**
     * 获得投注条目
     *
     * @param id 编号
     * @return 投注条目
     */
    BetEntryDO getBetEntry(Long id);

    /**
     * 获得投注条目分页
     *
     * @param pageReqVO 分页查询
     * @return 投注条目分页
     */
    PageResult<BetEntryDO> getBetEntryPage(BetEntryPageReqVO pageReqVO);

}
