package com.java25.server.base;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@Tag(name = "java14模块")
@RestController
@RequestMapping("/java14")
public class Java14Controller {

    /**
     * Java 14 底层优化（非预览正式特性）：
     * 1. G1 垃圾回收器支持 NUMA 内存分配优化，提升多路 CPU 大内存机器的访存性能；
     * 2. 支持 JFR（JDK Flight Recorder）事件流式传输，便于外部工具实时监控 JVM；
     * 3. 正式移除 CMS 垃圾回收器，精简 GC 维护成本并推动向 G1 / ZGC 迁移。
     */

    /**
     * switch 多个值，箭头语法
     */
    @Operation(summary = "switch 表达式")
    @GetMapping("/switch")
    public Map<String, Object> switchDemo() {
        Integer status = 0;
        String statusStr = "正常";
        switch (statusStr){
            case "异常", "禁用" -> status = 0;
            case "正常" -> status = 1;
        }
        return Map.of(
                "status", status
        );
    }


}