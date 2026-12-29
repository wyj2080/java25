package com.java25.server.base;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Tag(name = "java16模块")
@RestController
@RequestMapping("/java16")
public class Java16Controller {

    /**
     * Java 16 底层优化（非预览正式特性）：
     * 1. 支持弹性元空间（Elastic Metaspace），能更及时地把不再使用的类元数据内存归还给操作系统；
     * 2. 默认启用强封装 JDK 内部元素（--illegal-permit / 强封装内部 API），促使代码迁移到标准公开 API；
     * 3. 正式纳入 Alpine Linux / musl 与 Windows AArch64 端口，并增强 ZGC 并发线程栈处理。
     */

    /**
     * Stream.toList()（Java 16 新增）
     * 简化collect(Collectors.toList())，但会变成不可变数组
     */
    @Operation(summary = "Stream.toList")
    @GetMapping("/toList")
    public List<Integer> toListDemo() {
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list = list.stream().map(t -> t+1).toList();
        return list;
    }

    //-----------------------------------以下不太实用-----------------------------------

    /**
     * instanceof 模式匹配（Java 16 正式转正）
     * 匹配成功直接绑定变量，省掉强转那一行
     */
    @Operation(summary = "instanceof 模式匹配")
    @GetMapping("/instanceof")
    public Map<String, Object> instanceofDemo(@RequestParam(defaultValue = "text") String mode) {
        Object payload = "number".equals(mode) ? 42 : "  hello java 16  ";

        String description;
        if (payload instanceof String text && !text.isBlank()) {
            description = "字符串长度：" + text.strip().length();
        } else if (payload instanceof Integer num) {
            description = "整数翻倍：" + (num * 2);
        } else {
            description = "其他类型";
        }

        return Map.of("description", description);
    }

    /**
     * Records 不可变数据载体（Java 16 正式转正）
     * 适合 DTO、VO、接口返回结构，省去样板 getter/equals/hashCode/toString
     */
    @Operation(summary = "Record 数据类")
    @GetMapping("/record")
    public UserSummary recordDemo(@RequestParam(defaultValue = "alice") String name) {
        return new UserSummary(1001L, name.trim(), "ACTIVE");
    }

    public record UserSummary(Long id, String username, String status) {

    }


}