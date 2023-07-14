package com.zhuyin.app.util;



import com.zhuyin.app.entity.LogEntity;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

/**
 * @author zhuyin
 * 日志工具类,将日志封装成 java 实体类 的形式
 */
public class LogUtil {
    public static List<LogEntity> parseLog(String fileName) throws IOException {
        // 日志实体类集合
        List<LogEntity> logList = new LinkedList<>();
        // 使用 缓冲流 读取 日志中的信息
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;
        //封装成 LogEntity 并加入集合
        while((line = br.readLine()) != null){
            if(line.matches("\\d{4}-\\d{2}-\\d{2}.*")){
                String[] logs = line.split("\\| ");
                LogEntity le = new LogEntity();
                le.setDate(logs[0].trim());
                le.setLevel(logs[1].trim());
                le.setThread(logs[2].trim());
                le.setClassName(logs[3].substring(0,logs[3].lastIndexOf(".")));
                le.setMethodName(logs[3].substring(logs[3].lastIndexOf(".")+1,
                        logs[3].lastIndexOf(":")));
                le.setLineNumber(logs[3].substring(logs[3].lastIndexOf(":")+1));
                le.setMessage(logs[4]);
                logList.add(le);
            }
        }
        // 关闭 缓冲流
        br.close();
        // 返回 日志集合
        return logList;
    }
}
