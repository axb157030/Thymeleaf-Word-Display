package com.example.MySimpleApp.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @Controller
    public class HelloController {

        @GetMapping("/form")
        public String showForm() {
            return "form";
        }

        @PostMapping("/hello")
        public String sayHello(@RequestParam("word") String word, Model model) {
            model.addAttribute("word", word);
            return "hello";
        }
    }

}

