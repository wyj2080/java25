package com.java25.server.base;

import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.LongAdder;

@Tag(name= "java25模块")
@RestController
@RequestMapping("/java25")
public class Java25Controller {



    @Operation(summary = "java8的多线程")
    @GetMapping("/parallelStream")
    public JSONObject parallelStream() {
        LongAdder successCount = new LongAdder();
        List<Integer> list = new ArrayList<>();
        for (int i = 0; i < 10000; i++) {
            list.add(i);
        }
        list.parallelStream().forEach(t -> {
            successCount.increment();
        });
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("执行成功", successCount.sum());
        return jsonObject;
    }

    public List<Integer> get1() throws InterruptedException {
        Thread.sleep(2000);
        return Arrays.asList(1);
    }

    public List<Integer> get2() throws InterruptedException {
        Thread.sleep(2000);
        return Arrays.asList(2);
    }

    @Operation(summary = "虚拟线程")
    @GetMapping("/virtualThread")
    public JSONObject virtualThread() throws Exception{

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            Future<List<Integer>> list1 = executor.submit(() -> get1());
            Future<List<Integer>> list2 = executor.submit(() -> get2());
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("list1", list1.get());
            jsonObject.put("list2", list2.get());
            return jsonObject;
        }

        // 限制同时最多只有 50 个虚拟线程在访问数据库
//        Semaphore ioLimiter = new Semaphore(50);
//        ioLimiter.acquire(); // 拿到许可证才往下走
//        ioLimiter.release(); // 务必在 finally 中释放许可证
    }

    @Operation(summary = "查询")
    @GetMapping("/test")
    public JSONObject test(@RequestParam(name = "name", required = false)String name) {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        jsonObject.put("age", 30);
        jsonObject.put("active", true);
        return jsonObject;
    }



}
