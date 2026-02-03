package cn.iocoder.yudao.module.optical.dal.mysql.customer;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.framework.mybatis.core.mapper.BaseMapperX;
import cn.iocoder.yudao.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.iocoder.yudao.module.optical.controller.admin.customer.vo.CustomerPageReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.customer.CustomerDO;

/**
 * 眼镜门店-顾客信息 Mapper
 *
 * @author 芋道源码
 */
@Mapper
public interface CustomerMapper extends BaseMapperX<CustomerDO> {

    default PageResult<CustomerDO> selectPage(CustomerPageReqVO reqVO) {
        return selectPage(reqVO,
                new LambdaQueryWrapperX<CustomerDO>()
                        .likeIfPresent(CustomerDO::getName, reqVO.getName())
                        .eqIfPresent(CustomerDO::getSex, reqVO.getSex())
                        .likeIfPresent(CustomerDO::getMobile, reqVO.getMobile())
                        .eqIfPresent(CustomerDO::getAreaId, reqVO.getAreaId())
                        .likeIfPresent(CustomerDO::getAddress, reqVO.getAddress())
                        .betweenIfPresent(CustomerDO::getCreateTime, reqVO.getCreateTime())
                        .geIfPresent(CustomerDO::getPoints, reqVO.getPoints())
                        .eqIfPresent(CustomerDO::getStatus, reqVO.getStatus())
                        .orderByDesc(CustomerDO::getId));
    }

    default CustomerDO selectByMobile(String mobile) {
        return selectOne(CustomerDO::getMobile, mobile);
    }

    default List<CustomerDO> selectListByStatus(Integer status) {
        return selectList(CustomerDO::getStatus, status);
    }

}
