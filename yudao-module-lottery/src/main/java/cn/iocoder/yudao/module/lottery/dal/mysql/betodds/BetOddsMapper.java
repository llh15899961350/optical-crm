package cn.iocoder.yudao.module.lottery.dal.mysql.betodds;

import java.util.*;

import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betodds.BetOddsDO;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.module.lottery.controller.admin.betodds.vo.*;

/**
 * Mark Six Bet Odds Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface BetOddsMapper extends BaseMapperX<BetOddsDO> {

    default PageResult<BetOddsDO> selectPage(BetOddsPageReqVO reqVO) {
        return selectPage(reqVO, new LambdaQueryWrapperX<BetOddsDO>()
                .eqIfPresent(BetOddsDO::getPlanId, reqVO.getPlanId())
                .eqIfPresent(BetOddsDO::getOdds, reqVO.getOdds())
                .betweenIfPresent(BetOddsDO::getCreateTime, reqVO.getCreateTime())
                .orderByDesc(BetOddsDO::getId));
    }

}