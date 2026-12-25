package com.example.spring.q8;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BaseballController {

    private BaseballService service;

    public BaseballController(BaseballService service) {
        this.service = service;
    }

    @GetMapping(value = "/q8")
    public String gotoq8(Model model) {

        List<BaseballDomain> baseballList = service.findAll(); // 元data

        model.addAttribute("teams", baseballList);

        return "8/list";
    }

}
