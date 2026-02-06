package com.babu.log_analyzer.controller;

import com.babu.log_analyzer.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("logs", logService.getAllLogs());
        return "index";
    }

    @PostMapping("/analyze")
    public String analyzeLog(@RequestParam String rawLog, @RequestParam String level) {
        logService.processLog(rawLog, level);
        return "redirect:/";
    }
}