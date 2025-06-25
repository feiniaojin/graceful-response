package com.feiniaojin.gracefulresponse;

import com.feiniaojin.gracefulresponse.data.ResponseStatus;
import com.feiniaojin.gracefulresponse.function.ConvertFunction;

/**
 * 组件内部通用异常
 *
 * @author qinyujie
 */
public class GracefulResponseConvertException extends GracefulResponseException {

    private ConvertFunction function;

    public GracefulResponseConvertException() {
    }

    public GracefulResponseConvertException(String msg) {
        super(msg);
    }

    public GracefulResponseConvertException(String code, String msg) {
        super(msg);
        setCode(code);
    }

    public GracefulResponseConvertException(String msg, Throwable cause) {
        super(msg, cause);
    }

    public GracefulResponseConvertException(String code, String msg, Throwable cause) {
        super(msg, cause);
        setCode(code);
    }

    public GracefulResponseConvertException(String code, String msg, ConvertFunction function) {
        super(msg);
        setCode(code);
        this.function = function;
    }

    public GracefulResponseConvertException(String code, ConvertFunction function) {
        setCode(code);
        this.function = function;
    }

    public GracefulResponseConvertException(ResponseStatus responseStatus, Throwable cause) {
        super(responseStatus.getMsg(), cause);
    }

    public ConvertFunction getFunction() {
        return function;
    }

    public void setFunction(ConvertFunction function) {
        this.function = function;
    }
}
