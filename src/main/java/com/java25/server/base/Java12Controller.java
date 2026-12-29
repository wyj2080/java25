package com.java25.server.base;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;

@Tag(name = "java12模块")
@RestController
@RequestMapping("/java12")
public class Java12Controller {

    //Spring Boot内置执行器
    @Autowired
    private Executor executor;

    /**
     * Java 12 底层优化（非预览正式特性）：
     * 1. 优化 G1 垃圾回收器，支持应用空闲时自动归还多余内存给操作系统（更低的内存占用）及可中止的混合收集；
     * 2. 默认开启类数据共享归档（CDS），加快 JVM 启动速度；
     * 3. 统一 ARM64 架构底层代码库并内置 JMH 微基准测试套件，提升 CPU 调度与性能调优效率。
     */

    /**
     * indent() 缩进与 transform() 链式转换
     */
    @Operation(summary = "String 新增方法")
    @GetMapping("/string")
    public Map<String, Object> stringDemo() {
        String rawText = "Java 11\nJava 12";
        String indented = rawText.indent(2);//每行前增加n个空格，末尾补换行符

        String result = "  hello java 12  "
                .transform(String::strip)
                .transform(String::toUpperCase)
                .transform(s -> s + "!");

        return Map.of(
                "indented", indented,
                "transformed", result
        );
    }

    /**
     * CompletableFuture 新增异步异常处理（exceptionallyAsync）
     */
    @Operation(summary = "4. CompletableFuture 异步异常处理演示")
    @GetMapping("/future")
    public String futureDemo() throws Exception {
        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            //执行操作，比如查数据
            return "正常数据";
        }, executor).thenApply(result -> {
            return result+"2";
        }).exceptionallyAsync(ex -> {
            //与exceptionally的区别就是可以传入自定义线程池，比如在里面发日志同时避免阻塞原业务
            return "触发异步降级兜底数据（原因：" + ex.getCause().getMessage() + "）";
        }, executor);
        return future.get();
    }

    //-----------------------------------以下不太实用-----------------------------------

    /**
     * 拆2个流后合并
     */
    @Operation(summary = "Collectors.teeing")
    @GetMapping("/teeing")
    public Map<String, Object> teeingDemo() {
        List<Integer> scores = List.of(85, 92, 78, 96, 88);

        return scores.stream().collect(
                Collectors.teeing(
                        Collectors.summingInt(Integer::intValue),
                        Collectors.averagingInt(Integer::intValue),
                        (sum, avg) -> Map.of(
                                "总分", sum,
                                "平均分", avg
                        )
                )
        );
    }

    /**
     * 紧凑数字格式化
     * 线程不安全，还不适合大规模并发。不如自己手写
     */
    @Operation(summary = "CompactNumberFormat")
    @GetMapping("/api")
    public Map<String, Object> apiDemo() {
        NumberFormat cnFormat = NumberFormat.getCompactNumberInstance(Locale.CHINA, NumberFormat.Style.SHORT);
        cnFormat.setMaximumFractionDigits(1);
        NumberFormat usFormat = NumberFormat.getCompactNumberInstance(Locale.US, NumberFormat.Style.SHORT);

        return Map.of(
                "compactChina", cnFormat.format(15000),
                "compactUS", usFormat.format(15000)
        );
    }
}