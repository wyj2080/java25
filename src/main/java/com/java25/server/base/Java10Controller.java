package com.java25.server.base;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Tag(name = "java10模块")
@RestController
@RequestMapping("/java10")
public class Java10Controller {

    /**
     * Java 10 底层优化（非预览正式特性）：
     * 1. 容器感知增强（Docker Container Awareness），JVM 能识别 cgroup 内存与 CPU 限制，避免容器内误判宿主机资源；
     * 2. G1 垃圾回收器支持并行 Full GC（Parallel Full GC for G1），降低极端情况下兜底回收的停顿时间；
     * 3. 引入应用类数据共享（Application CDS），允许在多次启动间复用应用级类元数据，加快启动速度。
     */

    /**
     * var 局部变量类型推断（Java 10 正式转正）
     * 省去明显重复的类型声明，适合局部遍历、流式中间变量和长泛型；但不建议用于接口返回值或含义不明确的地方
     */
    @Operation(summary = "var")
    @GetMapping("/var")
    public void varDemo() {
        List<String> roles = List.of("ADMIN", "USER");
        for (var role : roles) {
            System.out.println(role);
        }
    }

    //-----------------------------------以下不太实用-----------------------------------

    /**
     * List.copyOf / Set.copyOf / Map.copyOf（Java 10 新增）
     * 基于已有集合生成不可变副本；若入参本身已是不可变集合，通常可直接复用，否则会做拷贝且同样拒绝 null
     */
    @Operation(summary = "集合 copyOf 拷贝")
    @GetMapping("/copyOf")
    public Map<String, Object> copyOfDemo() {
        var mutableList = new ArrayList<String>();
        mutableList.add("A");
        mutableList.add("B");

        List<String> copiedList = List.copyOf(mutableList);
        Set<String> copiedSet = Set.copyOf(mutableList);
        Map<String, Integer> copiedMap = Map.copyOf(Map.of("A", 1, "B", 2));

        // 修改原可变集合，不影响 copyOf 出来的副本
        mutableList.add("C");

        return Map.of(
                "mutableList", mutableList,
                "copiedList", copiedList,
                "copiedSet", copiedSet,
                "copiedMap", copiedMap
        );
    }

}