package com.zhuling.app.system.enums;

/**
 * @Date 2020/7/21 2:05 下午
 * @Created by haoqi
 */
public enum CodeEnum {
    OTP_2FA_FREQUENCY_EXCEEDED(100000100), // 验证码超出发送频率限制
    OTP_2FA_GA_INVALID(100000101), // 2FA GA OTP错误
    OTP_2FA_EMAIL_INVALID(100000102), // 2FA EMAIL OTP错误
    OTP_2FA_MOBILE_INVALID(100000103), // 2FA MOBILE OTP错误
    OTP_2FA_INVALID(100000104), // 2FA OTP错误
    OTP_2FA_QUOTA_EXCEEDED(100000110), // 验证码超出当前数量限制
    OTP_GT_INVALID(100000105),//GEETEST 错误
    OTP_INVALID(100000106),//OTP错误

    LOGIN_INVALID_ACCOUNT(100000200), // 账号密码错误
    LOGIN_FREEZE(100000202),//登陆冻结中
    LOGIN_NEEDED(100000203), // 需要先登陆

    ACCOUNT_EXIST(100000500),//账号已经存在
    ACCOUNT_INVALID(100000501), // 用户不存在，或用户角色不对
    ACCOUNT_SUSPEND(100000502),//账户停用
    ACCOUNT_BLACKLIST(100000503),//黑名单

    TWO_FA_NOT_BIND(1000000801),//2FA未绑定
    TWO_FA_CAN_NOT_EMPTY(1000000802),//2FA最少启用一个

    IP_WHITE_NEEDED(100001101), // 需要满足IP白名单

    REGISTER_FAIL(100100000),//short unique code生成失败等
    KYC_NEEDED(100100002), // 需要先通过KYC认证
    MOBILE_FORMAT_INVALID(100100004), // 手机号格式错误

    SMS_LIMIT(100100005),//SMS发送条数限制(基于手机号限制)
    SMS_VALID_CODE_TIME_LIMIT(100100006),//SMS验证码发送时间间隔太短限制(基于手机号限制)
    SMS_VALID_CODE_ERROR(100100007), //验证码错误
    SMS_VALID_CODE_INVALID(100100008), //验证码验证失效

    UNEXPECTED_ERROR(101000000),//通用异常

    SUCCESS(0),
    FAIL(-1),
    ERROR_REQUEST(1100),
    CONTINUE(-2),
    ERROR_CODE_ENUM(-3),
    TOKEN_INVALID(9999), // token失效

    //企业不存在
    COMPANY_NOT_EXIST(1121),
    //企业未添加
    COMPANY_NOT_ADD(1122),
    //企业未添加
    COMPANY_NOT_ERROR(1123),
    //商户账户余额不足
    COMPANY_NO_MONEY(1170),
    //商户暂未开通银行账户
    COMPANY_NOT_ACCOUNT(1173),
    //商户未设置服务费率与税率
    COMPANY_NOT_TAX(1174),
    //商户账户编号不一致/账号不存在
    COMPANY_ACCOUNT_INCONSISTENT(1191),

    //手机号码已绑定
    MEMBER_EXIST_MOBILE(1131),
    //身份证号已绑定
    MEMBER_EXIST_ID_CARD_NO(1132),
    //用户非个人用户
    MEMBER_NOT_PERSON(1133),
    //该人员不是您企业的自由职业者
    MEMBER_NOT_YOURS(1141),
    //该身份证号人员不存在
    MEMBER_NOT_EXIST_ID_CARD_NO(1151),
    //自由职业者User_source_id 未添加
    MEMBER_NOT_EXIST_USER_SOURCE_ID(1154),
    //接单人本月接单超过%,.2f元,请修改订单金额。本月已使用金额%,.2f元，本月剩余可用接单金额为%,.2f元
    MEMBER_EXCESS(1153),
    //账户可提现金额不足
    MEMBER_NO_MONEY(1169),

    //重复订单号
    ORDER_EXIST(1152),
    //项目不存在
    ORDER_NOT_EXIST(1161),
    //该订单未接单
    ORDER_NOT_RECEIVE(1162),
    //该订单已经被提现
    ORDER_HAD_WITHDRAW(1163),
    //项目数据异常，不存在接单人员。
    ORDER_NOT_MEMBER(1164),
    //项目数据异常，不存在发单单位。
    ORDER_NOT_COMPANY(1167),


    //提现用户暂未绑定付款企业
    WITHDRAW_NOT_PAYER(1165),
    //提现用户绑定的付款企业不是当前统一信用代码企业
    WITHDRAW_PAYER_NOT_YOURS(1166),


    //数据异常，不存在银行编号。
    CARD_NO_NOT_EXIST(1168),

    //支付渠道尚未开通
    PAY_CHANNEL_NOT_EXIST(1175),
    //   客户提现服务税费共计 " + totalFee + "元，不足支付划账费用 " + withdrawFee + "元， 支付失败
    TAX_FEE_EXCEED(1177),

    //自由职业者签字图片 类型错误
    SIGN_IMAGE_ERROR_TYPE(1110),
    //请上传签字图片
    SIGN_IMAGE_NOT_EXIST(1111),

    //支付成功
    PAY_SUCCESS(1800),
    //支付处理中
    PAYING(1801),
    //支付失败
    PAY_FAIL(1802),
    //未发起结账s
    PAY_NOT_EXIST(1803),

    //未提现
    WITHDRAW_NOT_EXIST(1804),

    //订单已经支付成功-不能重复支付（只有支付失败订单才可以）
    PAY_ORDER_HAD_PAIED(1805),

    //获取实人认证Token失败
    ALI_RP_TOKEN_ERROR(1101),
    //获取实人认证结果失败
    ALI_RP_RESULT_ERROR(1102),

    //HEADER 参数验证错误
    AUTH_FIELD_ERROR(1104),
    //未知帐户
    AUTH_NOT_FOUND_USER(1105),
    //帐户没有企业关联
    AUTH_NOT_FOUND_COMPANY(1106),
    //帐号验证错误
    AUTH_CHECK_ERROR(1107),
    //IP 验证错误
    AUTH_IP_CHECK_ERROR(1108),
    //临登宝用户未添加此企业
    LDB_COMPANY_NOT_EXIST(2120),
    //无此税务局编码
    LDB_TAX_OFFICE_NOT_EXIST(2130),
    //临登用户-充值账户不存在
    LDB_ACCOUNT_NOT_EXIST(2170),
    //查无此人
    LDB_PERSON_NOT_EXIST(2151),
    //临登宝-添加人员接口-批量添加数量限制
    LDB_ADD_PERSON_SISE_LIMIT(2152),
    //临登宝-添加人员接口-存在信息不完整人员保存失败
    LDB_ADD_PERSON_INFO_FAILED(2153),

    PERSON_AUTH_ERROR(3001),//人员要素检验失败-不一致
    PERSON_AUTH_NOT(3002),//人员要素检验失败-未认证
    PERSON_AUTH_CANCEL(3003),//人员要素检验失败-已注销
    PERSON_AUTH_ELSE(3004),//人员要素检验失败-其他情况未明

    //系统繁忙
    SYSTEM_BUSY(1900);

    private final int code;

    CodeEnum(int code) {
        this.code = code;
    }

    public int getCode() {
        return code;
    }

    public static CodeEnum getCode(int code) {
        CodeEnum[] values = CodeEnum.values();
        for (CodeEnum value : values) {
            if (value.getCode() == code) {
                return value;
            }
        }
        return ERROR_CODE_ENUM;
    }
}
