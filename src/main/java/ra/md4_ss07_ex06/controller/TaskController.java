package ra.md4_ss07_ex06.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ra.md4_ss07_ex06.model.entity.Task;
import ra.md4_ss07_ex06.model.service.impl.TaskService;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    @Autowired
    TaskService taskService;

    @GetMapping
    public String getTasks(Model model) {
        model.addAttribute("tasks", taskService.getTasks());
        return "listTasks";
    }

    @GetMapping("/init")
    public String initTasks(Model model) {
        taskService.initData();
        model.addAttribute("tasks", taskService.getTasks());
        return "listTasks";
    }

    @GetMapping("/add")
    public String addTask(Model model) {
        model.addAttribute("task", new Task());
        return "addTask";
    }

    @PostMapping("/add")
    public String addTask(@ModelAttribute Task task, Model model) {
        if (task.getTaskName().trim().isEmpty()){
            model.addAttribute("task", task);
            model.addAttribute("emptyError", true);
            return "addTask";
        }
        if (taskService.isExist(task.getTaskName())){
            model.addAttribute("task", task);
            model.addAttribute("existError", true);
            return "addTask";
        }
        if (task.getDescription().trim().isEmpty()){
            model.addAttribute("task", task);
            model.addAttribute("descEmptyError", true);
            return "addTask";
        }
        taskService.save(task);
        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editTask(Model model, @PathVariable Integer id) {
        model.addAttribute("task", taskService.getTaskById(id));
        return "editTask";
    }

    @PostMapping("/edit/{id}")
    public String editTask(@ModelAttribute Task task, @PathVariable Integer id) {
        taskService.edit(task);
        return "redirect:/tasks";
    }

    @GetMapping("/delete/{id}")
    public String deleteTask(@PathVariable Integer id) {
        taskService.delete(id);
        return "redirect:/tasks";
    }
}
