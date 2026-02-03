package cn.iocoder.yudao.module.optical.enums;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;

/**
 * Optical Crm 错误码枚举类
 *
 * Optical Crm 系统，使用 1-060-000-000 段
 */
public interface ErrorCodeConstants {

    // ========== 顾客模块 1_060_001_000 ==========
    ErrorCode CUSTOMER_NOT_EXISTS = new ErrorCode(1_060_001_000, "顾客信息不存在");
    ErrorCode CUSTOMER_MOBILE_EXISTS = new ErrorCode(1_060_001_001, "【{}】手机号已经存在");

    // ========== 配镜信息 1_060_002_000 ==========
    ErrorCode FITTING_NOT_EXISTS = new ErrorCode(1_060_002_000, "配镜信息不存在");

}
