package org.zerock.daily_0303.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ProductController {

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/product/list")
    public String list() {
        return "product/list";
    }

    @GetMapping("/product/add")
    public String add() {
        return "product/add";
    }
}
