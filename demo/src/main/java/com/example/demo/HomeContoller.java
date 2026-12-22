package com.example.demo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeContoller {
    private UseCount useCount;

    public HomeContoller() {
        this.useCount = new UseCount();
    }

    @GetMapping("/")
    public int getHome() {
        return this.useCount.getCount();
    }

}
