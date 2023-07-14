package com.zhuyin.app.controller;

import com.zhuyin.app.entity.EmploymentInfo;
import com.zhuyin.app.service.EmploymentInfoService;
import com.zhuyin.app.util.Result;
import org.apache.log4j.net.TelnetAppender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhuyin
 */
@RequestMapping("api/statistics")
@RestController
public class Statistics {

    @Autowired
    private EmploymentInfoService employmentInfoService;

    /**
     * 就业率
     *
     * @return 返回近五年的就业率
     */
    @RequestMapping("report")
    public Result reportGraph() {


        List<Double> empData = new ArrayList<>();

        List<EmploymentInfo> list = employmentInfoService.selectWithGraduateByJoin();

        String[]  year  = new String[]{"2018","2019","2020","2021","2022"};

        for (String y : year) {
            int ans = 0;
            for (EmploymentInfo e : list) {
                if (e.getGraduate().getGrade().equals(y)) {
                    ans++;
                }
            }
            double rate = ans / 300.00;
            System.out.println(y + "年的就业率是：" + rate);

            empData.add(rate);
        }

        return Result.ok(0, "success", empData);
    }

    @RequestMapping("rose")
    public Result roseGraph() {
        List<Integer> empData = new ArrayList<>();
        List<EmploymentInfo> list = employmentInfoService.selectWithGraduateByJoin();

        String[]  empType  = new String[]{"就业","考公","考研","事业单位","创业"};

        for (String y : empType) {
            int ans = 0;
            for (EmploymentInfo e : list) {
                if (e.getGraduate().getGrade().equals(y)) {
                    ans++;
                }
            }
            empData.add(ans);
        }
        return Result.ok(0, "success", empData);
    }


}









