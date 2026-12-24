package com.java25.server.java25;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ObjectNode;

@Tag(name= "java25模块")
@RestController
@RequestMapping("/java25")
public class Java25Controller {


    @Operation(summary = "查询")
    @GetMapping("/test")
    public ObjectNode test(@RequestParam("name")String name) {
        ObjectNode objectNode =  new ObjectMapper().createObjectNode();
        objectNode.put("name", name);
        objectNode.put("age", 30);
        objectNode.put("active", true);
        return objectNode;
    }

}
