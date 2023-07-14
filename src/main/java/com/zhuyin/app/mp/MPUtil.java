package com.zhuyin.app.mp;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.DataSourceConfig;
import com.baomidou.mybatisplus.generator.config.GlobalConfig;
import com.baomidou.mybatisplus.generator.config.PackageConfig;
import com.baomidou.mybatisplus.generator.config.StrategyConfig;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;
import lombok.extern.slf4j.Slf4j;

/**
 * @author zhuyin
 */
@Slf4j
public class MPUtil {
    public static void main(String[] args) {

        // mp的核心实例，用于生成代码
        AutoGenerator generator = new AutoGenerator();

        // 设置全局配置
        generator.setGlobalConfig(initGlobalConfig());

        // 设置数据源
        generator.setDataSource(initDataSourceConfig());

        // 设置java包配置
        generator.setPackageInfo(initPackageConfig());

        // 设置ORM映射策略
        generator.setStrategy(initStrategyConfig());

        // 执行生成器
        generator.execute();

        log.info("生成完毕...");
    }

    /**
     * 初始化全局配置
     */
    private static GlobalConfig initGlobalConfig() {

        // mp全局配置实例，用于全局配置
        GlobalConfig globalConfig = new GlobalConfig();

        // 设置代码生成的位置：到java目录即可，再深层的目录是java包，需要在后面的包配置中配置
        globalConfig.setOutputDir("C:\\code\\nginx");

        // 不打开输出目录
        globalConfig.setOpen(true);

        // 设置开发人员
        globalConfig.setAuthor("不解风情又何妨");

        // 配置日期类型为java.util.Date
        globalConfig.setDateType(DateType.ONLY_DATE);

        // 设置主键自增
        globalConfig.setIdType(IdType.AUTO);

        // 设置各层代码的命名规则
        globalConfig.setEntityName("%s");
        globalConfig.setMapperName("%sMapper");
        globalConfig.setXmlName("%sMapper");
        globalConfig.setServiceName("%sService");
        globalConfig.setServiceImplName("%sServiceImpl");
        globalConfig.setControllerName("%sController");

        // 覆盖原有文件
        globalConfig.setFileOverride(true);

        return globalConfig;
    }

    /**
     * 初始化数据源
     */
    private static DataSourceConfig initDataSourceConfig() {
        // 设置数据源
        DataSourceConfig dataSourceConfig = new DataSourceConfig();

        // 数据源四项
        dataSourceConfig.setDriverName("com.mysql.cj.jdbc.Driver");
        dataSourceConfig.setUrl("jdbc:mysql://localhost:3306/eis?serverTimezone=UTC&useUnicode=true&characterEncoding=utf8");
        dataSourceConfig.setUsername("root");
        dataSourceConfig.setPassword("dsw521");

        return dataSourceConfig;
    }

    /**
     * 初始化java包配置
     */
    private static PackageConfig initPackageConfig() {

        // 设置包配置
        PackageConfig packageConfig = new PackageConfig();

        // 设置父包：mp代码都生成在这个java包中，默认为 "com.baomidou"
        packageConfig.setParent("com.zhuyin.app");

        packageConfig.setMapper("mapper");
        packageConfig.setEntity("entity");
        packageConfig.setXml("mapper");
        packageConfig.setService("service");
        packageConfig.setServiceImpl("service.impl");
        packageConfig.setController("controller");

        return packageConfig;
    }

    /**
     * 初始化ORM映射策略
     */
    private static StrategyConfig initStrategyConfig() {

        // 设置ORM映射策略
        StrategyConfig strategyConfig = new StrategyConfig();

        // 设置表名：根据哪个表生成MP文件
//        strategyConfig.setInclude("admin_user","graduate","employment_info","company","notice","slides","comment","curriculum_vitae");
        strategyConfig.setInclude("resume");
        // 将数据库中的字段名由下划线风格映射为驼峰风格
        strategyConfig.setColumnNaming(NamingStrategy.underline_to_camel);

        // 将数据库中的表名由下划线风格映射为驼峰风格
        strategyConfig.setNaming(NamingStrategy.underline_to_camel);

        // 实体类使用LOMBOK注解
        strategyConfig.setEntityLombokModel(true);

        // 控制器使用@RestController
        strategyConfig.setRestControllerStyle(true);

        // 控制器的@RequestMapping中的URL前缀使用连字符
        strategyConfig.setControllerMappingHyphenStyle(true);

        return strategyConfig;
    }
}


