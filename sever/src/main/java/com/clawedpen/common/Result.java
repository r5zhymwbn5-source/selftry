package com.clawedpen.common;

/**
 * 通用返回结果封装类
 * @param <T> 数据类型
 */
public class Result<T> {
    /** 状态码：200=成功，500=失败 */
    private int code;
    /** 提示消息 */
    private String message;
    /** 返回数据 */
    private T data;

    private Result() {}

    /** 成功返回（无数据） */
    public static <T> Result<T> ok() {
        Result<T> r = new Result<>();
        r.code = 200;
        r.message = "操作成功";
        return r;
    }

    /** 成功返回（带数据） */
    public static <T> Result<T> ok(T data) {
        Result<T> r = new Result<>();
        r.code = 200;
        r.message = "操作成功";
        r.data = data;
        return r;
    }

    /** 失败返回 */
    public static <T> Result<T> error(String message) {
        Result<T> r = new Result<>();
        r.code = 500;
        r.message = message;
        return r;
    }

    // ==================== Getter/Setter ====================
    public int getCode() { return code; }
    public void setCode(int code) { this.code = code; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}