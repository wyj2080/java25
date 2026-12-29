package com.java25.server.base;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Tag(name = "java9模块")
@RestController
@RequestMapping("/java9")
public class Java9Controller {

    /**
     * Java 9 底层优化（非预览正式特性）：
     * 1. 引入模块化系统（JPMS / Jigsaw），将 JDK 拆分为模块并支持用 jlink 定制精简运行时；
     * 2. 默认启用 G1 垃圾回收器（替代 CMS 成为默认 GC），并引入压缩字符串（Compact Strings）降低堆内存占用；
     * 3. 统一 JVM 日志系统（Unified JVM Logging，-Xlog）并新增多版本 JAR（Multi-Release JAR）支持。
     */

    /**
     * List.of / Set.of / Map.of（Java 9 新增）
     * 不可变集合，代替Arrays.asList等
     */
    @Operation(summary = "collectionOf")
    @GetMapping("/collectionOf")
    public Map<String, Object> collectionOfDemo() {
        List<String> lists = List.of("A", "B");
        Set<Integer> sets = Set.of(200, 404, 500);
        Map<String, Integer> map = Map.of(
                "key1", 1000,
                "key2", 200
        );
        return Map.of(
                "lists", lists,
                "sets", sets,
                "map", map
        );
    }

    //-----------------------------------以下不太实用-----------------------------------

    /**
     * Stream 新增 takeWhile / dropWhile / ofNullable（Java 9 新增）
     * 适合有序流截断，但业务里经常需要全量过滤，实际用得不如 filter 频繁
     */
    @Operation(summary = "Stream 增强方法")
    @GetMapping("/stream")
    public Map<String, Object> streamDemo() {
        List<Integer> nums = List.of(1, 2, 3, 10, 4, 5);
        // 遇到第一个不满足条件的元素（10）就停止
        List<Integer> taken = nums.stream().takeWhile(n -> n < 5).toList();
        // 丢弃前缀满足条件的元素，保留从 10 开始的后续元素
        List<Integer> dropped = nums.stream().dropWhile(n -> n < 5).toList();
        return Map.of(
                "taken", taken,
                "dropped", dropped
        );
    }

}