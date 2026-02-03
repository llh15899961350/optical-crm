package cn.iocoder.yudao.module.optical.service.fitting;

import java.util.List;
import cn.iocoder.yudao.framework.common.pojo.PageResult;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingPageReqVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingRespVO;
import cn.iocoder.yudao.module.optical.controller.admin.fitting.vo.FittingSaveReqVO;
import cn.iocoder.yudao.module.optical.dal.dataobject.fitting.FittingDO;
import jakarta.validation.Valid;

/**
 * 配镜信息 Service 接口
 *
 * @author 芋道源码
 */
public interface FittingService {

    /**
     * 创建配镜信息
     *
     * @param createReqVO 创建信息
     * @return 编号
     */
    Long createFitting(@Valid FittingSaveReqVO createReqVO);

    /**
     * 更新配镜信息
     *
     * @param updateReqVO 更新信息
     */
    void updateFitting(@Valid FittingSaveReqVO updateReqVO);

    /**
     * 删除配镜信息
     *
     * @param id 编号
     */
    void deleteFitting(Long id);

    /**
     * 批量删除配镜信息
     *
     * @param ids 编号
     */
    void deleteFittingListByIds(List<Long> ids);

    /**
     * 获得配镜信息
     *
     * @param id 编号
     * @return 配镜信息
     */
    FittingDO getFitting(Long id);

    /**
     * 获得配镜信息分页
     *
     * @param pageReqVO 分页查询
     * @return 配镜信息分页
     */
    PageResult<FittingRespVO> getFittingPage(FittingPageReqVO pageReqVO);

}
