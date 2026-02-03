package cn.iocoder.yudao.module.optical.enums;

/**
 * Optical Crm 操作日志枚举 目的：统一管理，也减少 Service 里各种“复杂”字符串
 *
 * @author 芋道源码
 */
public interface LogRecordConstants {

    // ======================= OPTICAL_CRM 顾客 =======================

    String OPTICAL_CUSTOMER_KEY_NAME = "customer";
    String OPTICAL_CUSTOMER_TYPE = "OPTICAL-CRM 顾客";
    String OPTICAL_CUSTOMER_CREATE_SUB_TYPE = "创建顾客";
    String OPTICAL_CUSTOMER_CREATE_SUCCESS = "创建了顾客【{{#customer.name}}】";
    String OPTICAL_CUSTOMER_UPDATE_SUB_TYPE = "更新顾客";
    String OPTICAL_CUSTOMER_UPDATE_SUCCESS = "更新了顾客【{{#customer.name}}】: {_DIFF{#updateReqVO}}";
    String OPTICAL_CUSTOMER_DELETE_SUB_TYPE = "删除顾客";
    String OPTICAL_CUSTOMER_DELETE_SUCCESS = "删除了顾客【{{#customer.name}}】";

    // ======================= OPTICAL_CRM 配镜信息 =======================

    String OPTICAL_FITTING_KEY_NAME = "fitting";
    String OPTICAL_FITTING_TYPE = "OPTICAL-CRM 配镜信息";
    String OPTICAL_FITTING_CREATE_SUB_TYPE = "创建配镜信息";
    String OPTICAL_FITTING_CREATE_SUCCESS = "创建了配镜信息【{{#customer.name}}】,其价格为【{{#fitting.price}}】元";
    String OPTICAL_FITTING_UPDATE_SUB_TYPE = "更新配镜信息";
    String OPTICAL_FITTING_UPDATE_SUCCESS = "更新了配镜信息【{{#id}}】: {_DIFF{#updateReqVO}}";
    String OPTICAL_FITTING_DELETE_SUB_TYPE = "删除配镜信息";
    String OPTICAL_FITTING_DELETE_SUCCESS = "删除了配镜信息【{{#id}}】";

}
