package cn.iocoder.yudao.module.lottery.dal.mysql.betentry;

import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.lottery.controller.admin.betentry.vo.BetEntryPageReqVO;
import cn.iocoder.yudao.module.lottery.dal.dataobject.betentry.BetEntryDO;

/**
 * 投注条目 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface BetEntryMapper extends BaseMapperX<BetEntryDO> {

    default PageResult<BetEntryDO> selectPage(BetEntryPageReqVO reqVO) {
        return selectPage(reqVO,
                new LambdaQueryWrapperX<BetEntryDO>()
                        .betweenIfPresent(BetEntryDO::getCreateTime, reqVO.getCreateTime())
                        .eqIfPresent(BetEntryDO::getValue, reqVO.getValue())
                        .eqIfPresent(BetEntryDO::getRegion, reqVO.getRegion())
                        .eqIfPresent(BetEntryDO::getColor, reqVO.getColor())
                        .eqIfPresent(BetEntryDO::getType, reqVO.getType())
                        .eqIfPresent(BetEntryDO::getSortOrder, reqVO.getSortOrder())
                        .orderByDesc(BetEntryDO::getId));
    }

}
