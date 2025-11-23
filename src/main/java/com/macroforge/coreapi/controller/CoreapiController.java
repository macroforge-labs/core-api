package com.macroforge.coreapi.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coreapi")
public class CoreapiController {

    @GetMapping("/{id}")
    public String getCoreapi(@PathVariable String id) {
        return "core-api data for ID: " + id;
    }
}
