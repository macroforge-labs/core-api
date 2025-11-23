package com.macroforge.coreapi.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v2")
public class CoreapiController {

    @GetMapping("/{id}")
    public String getCoreapi(String unusedParam, @PathVariable String id) {
        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
