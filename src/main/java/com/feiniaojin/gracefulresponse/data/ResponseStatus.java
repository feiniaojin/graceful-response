package com.feiniaojin.gracefulresponse.data;

import com.feiniaojin.gracefulresponse.function.ConvertFunction;

import java.util.function.Function;

/**
 * @author <a href="mailto:qinyujie@gingo.cn">Yujie</a>
 * @version 0.1
 */
public interface ResponseStatus {
    /**
     * 设置响应码.
     *
     * @param code 设置的响应码.
     */
    default void setCode(String code) {

    }

    /**
     * 获得响应码.
     *
     * @return 状态码
     */
    String getCode();

    /**
     * 设置响应提示信息.
     *
     * @param msg 设置响应提示信息.
     */
    default void setMsg(String msg) {

    }

    /**
     * 获得响应信息.
     *
     * @return
     */
    String getMsg();

    /**
     * 设置转换函数
     * @param func
     */
    void setConvertMsg(ConvertFunction func);
    /**
     * 添加一个转换消息的消息处理器
     * @return 默认返回null不转换
     */
    default ConvertFunction convertMsg() {
        return null;
    }
}
