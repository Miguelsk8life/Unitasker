package ru.itis.demo.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class PagesController {
    @GetMapping("/user/start")
    public String getStartPage() {
        return "others/start_page";
    }

    @GetMapping("/success")
    public String getSuccessPage() {
        return "others/success_page";
    }

    @GetMapping("/main_page")
    public String getMainPage() {
        return "redirect:/html/main_page.html";
    }

    @GetMapping("/tasks/creation_tasks_page")
    public String getCreationTasksPage() {
        return "tasks/creation_tasks_page";
    }


}

