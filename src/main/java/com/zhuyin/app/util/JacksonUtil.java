package com.zhuyin.app.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import lombok.SneakyThrows;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Map;

/**
 * @author JoeZhou
 */
public class JacksonUtil {

    /**
     * 构造一个ObjectMapper核心对象并进行一些配置：
     * 1. null值不参与序列化过程
     * 2. Date类型数据在序列化的过程中不会被转换成时间戳
     * 3. Date类型数据按照指定的模板进行序列化
     */
    private static ObjectMapper objectMapper = new ObjectMapper()
            .setSerializationInclusion(JsonInclude.Include.NON_NULL)
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
            .setDateFormat(new SimpleDateFormat("yyyy/MM/dd hh:mm:ss"));

    /**
     * 通过Jackson将数据转换为前端需要的JSON响应格式字符串
     *
     * @param code 响应状态码，正数表示成功，零或负数表示失败
     * @param msg  响应消息
     * @param data 响应数据
     * @return 前端需要的JSON响应格式字符串
     */
    @SneakyThrows
    public static String build(int code, String msg, Object data) {
        Map<String, Object> resultMap = new HashMap<>(3);
        resultMap.put("code", code);
        resultMap.put("msg", msg);
        resultMap.put("data", data);
        return objectMapper.writeValueAsString(resultMap);
    }

    /**
     * 仅传递响应数据时，响应状态码视为1，响应消息视为success
     *
     * @param data 响应数据
     * @return 前端需要的JSON响应格式字符串
     */
    @SneakyThrows
    public static String build(Object data) {
        return build(1, "success", data);
    }

    /**
     * 仅传递响应状态码和响应消息时，响应数据视为为null
     *
     * @param code 响应状态码
     * @param msg  响应消息
     * @return 前端需要的JSON响应格式字符串
     */
    @SneakyThrows
    public static String build(int code, String msg) {
        return build(code, msg, null);
    }

    /**
     * 将JSON字符串中的code值解析为int并返回
     *
     * @param jsonStr 符合JSON格式的字符串
     * @return 解析后的code数据
     */
    @SneakyThrows
    public static int parseCode(String jsonStr) {
        return (int)objectMapper.readValue(jsonStr, Map.class).get("code");
    }

    /**
     * 将JSON字符串中的msg值解析为String并返回
     *
     * @param jsonStr 符合JSON格式的字符串
     * @return 解析后的msg数据
     */
    @SneakyThrows
    public static String parseMsg(String jsonStr) {
        return (String) objectMapper.readValue(jsonStr, Map.class).get("msg");
    }

    /**
     * 将JSON字符串中的data值解析为Map并返回
     *
     * @param jsonStr 符合JSON格式的字符串
     * @return 解析后的data数据
     */
    @SneakyThrows
    public static Map parseData(String jsonStr) {
        return (Map) objectMapper.readValue(jsonStr, Map.class).get("data");
    }
}
