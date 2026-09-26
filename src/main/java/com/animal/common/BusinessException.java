package com.animal.common;

public class BusinessException extends RuntimeException {

    //状态码
    private Integer code;

    /**
     * 业务异常
     * @param message 错误信息
     * */
    public BusinessException(String message) {
        super(message);
        this.code = 500;
    }

    /**
     * 自定义状态码
     * @param code 状态码
     * @param message 报错信息
     * */
    public BusinessException(Integer code, String message) {
        super(message);
        this.code = code;
    }

    /**
     * 获取状态码
     * @return code 错误码
     * */
    public Integer getCode() {
        return code;
    }
}
