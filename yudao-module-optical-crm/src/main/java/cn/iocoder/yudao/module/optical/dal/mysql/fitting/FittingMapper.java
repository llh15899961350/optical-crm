package cn.iocoder.yudao.module.optical.dal.mysql.fitting;

import org.apache.ibatis.annotations.Mapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import cn.hutool.core.util.ObjectUtil;
import cn.iocoder.yudao.framework.common.enums.CommonStatusEnum;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.MPJLambdaWrapperX;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingRespVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.customer.CustomerDO;
import cn.iocoder.yudao.module.optical.dal.dataobject.fitting.FittingDO;

/**
 * 配镜信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface FittingMapper extends BaseMapperX<FittingDO> {

    /*
     * default PageResult<FittingDO> selectPage(FittingPageReqVO reqVO) { return selectPage(reqVO,
     * new LambdaQueryWrapperX<FittingDO>() .eqIfPresent(FittingDO::getCustomerId,
     * reqVO.getCustomerId()) .eqIfPresent(FittingDO::getFrameId, reqVO.getFrameId())
     * .eqIfPresent(FittingDO::getLensId, reqVO.getLensId()) .eqIfPresent(FittingDO::getPd,
     * reqVO.getPd()) .eqIfPresent(FittingDO::getPrice, reqVO.getPrice())
     * .betweenIfPresent(FittingDO::getFittingDate, reqVO.getFittingDate())
     * .eqIfPresent(FittingDO::getRemark, reqVO.getRemark())
     * .betweenIfPresent(FittingDO::getCreateTime, reqVO.getCreateTime())
     * .orderByDesc(FittingDO::getId)); }
     */

    // PageResult<FittingRespVO> selectPage(FittingPageReqVO reqVO);

    default PageResult<FittingRespVO> selectPage(FittingPageReqVO reqVO) {
        MPJLambdaWrapper<FittingDO> mpjBaseJoin = new MPJLambdaWrapperX<FittingDO>()
                .eqIfPresent(FittingDO::getPrice, reqVO.getPrice())
                .eqIfPresent(FittingDO::getFrameId, reqVO.getFrameId())
                .eqIfPresent(FittingDO::getLensId, reqVO.getLensId())
                .eqIfPresent(FittingDO::getPd, reqVO.getPd())
                .betweenIfPresent(FittingDO::getFittingDate, reqVO.getFittingDate())
                .betweenIfPresent(FittingDO::getCreateTime, reqVO.getCreateTime())
                .selectAll(FittingDO.class)
                .selectAs(CustomerDO::getName, FittingRespVO::getCustomerName)
                .select(CustomerDO::getMobile)
                .innerJoin(CustomerDO.class, CustomerDO::getId, FittingDO::getCustomerId)
                .eq(CustomerDO::getStatus, CommonStatusEnum.ENABLE.getStatus())
                .orderByDesc(FittingDO::getId);
        if (ObjectUtil.isNotEmpty(reqVO.getCustomerName())) {
            mpjBaseJoin = mpjBaseJoin.like(CustomerDO::getName, reqVO.getCustomerName());
        }

        if (ObjectUtil.isNotEmpty(reqVO.getMobile())) {
            mpjBaseJoin = mpjBaseJoin.like(CustomerDO::getMobile, reqVO.getMobile());
        }

        return selectJoinPage(reqVO, FittingRespVO.class, mpjBaseJoin);

    }

}
