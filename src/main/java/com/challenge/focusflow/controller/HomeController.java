package com.challenge.focusflow.controller;

import com.challenge.focusflow.model.Tarea;
import com.challenge.focusflow.service.TareaService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    private final TareaService service;

    public HomeController(TareaService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("tarea", new Tarea());
        model.addAttribute("tareas", service.listar());

        return "index";

    }

    @PostMapping("/agregar")
    public String agregar(@ModelAttribute Tarea tarea) {

        service.agregar(tarea);

        return "redirect:/";

    }

    @GetMapping("/plan")
    public String plan(Model model) {

        model.addAttribute("plan", service.generarPlan());

        return "plan";

    }

    @GetMapping("/completar/{id}")
    public String completar(@PathVariable Long id) {

        service.completar(id);

        return "redirect:/plan";

    }

}