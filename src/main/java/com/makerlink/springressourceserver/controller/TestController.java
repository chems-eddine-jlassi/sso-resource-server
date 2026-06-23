package com.makerlink.springressourceserver.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resourceserver01")
public class TestController {

    @GetMapping("")
    public String home() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return "home public string";
    }

    @GetMapping("/demo/public")
    public String demoPublic() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return "demo public string";
    }

    @PreAuthorize("hasAuthority('ARTICLE_READ')")
    @GetMapping("/demo/read")
    public String read() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return "demo read string";
    }

    @PreAuthorize("hasAuthority('ARTICLE_WRITE')")
    @GetMapping("/demo/write")
    public String write() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        return "demo write string";
    }
}
