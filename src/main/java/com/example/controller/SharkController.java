package com.example.controller;

import com.example.entity.Shark;
import com.example.service.SharkService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class SharkController {
    private final SharkService sharkService;
    @Autowired
    public SharkController (SharkService sharkService) {
        this.sharkService = sharkService;
    }

    @GetMapping ("/getAllSharks")
    public String getAllSharks (Model model) {
        List<Shark> list = sharkService.getAllSharks();
        model.addAttribute("sharks", list);
        return "sharks";
    }

    @GetMapping ("/getShark")
    public String getShark (Model model, @RequestParam ("id") Integer id) {
        Shark shark = sharkService.getShark(id);
        model.addAttribute("shark", shark);
        return "shark";
    }

    @GetMapping ("/createShark")
    public String createShark (Model model) {
        Shark shark = new Shark();
        model.addAttribute("shark", shark);
        model.addAttribute("url", "/afterCreateShark");
        return "shark-form";
    }

    @PostMapping ("/afterCreateShark")
    public String afterCreateShark (@ModelAttribute ("Shark") Shark shark) {
        sharkService.createShark(shark);
        return "redirect:/getShark?id=" + shark.getId();
    }

    @GetMapping ("/updateShark")
    public String updateShark (Model model, @RequestParam ("id") Integer id) {
        Shark shark = sharkService.getShark(id);
        model.addAttribute("shark", shark);
        model.addAttribute("url", "afterUpdateShark");
        return "shark-form";
    }

    @PostMapping ("/afterUpdateShark")
    public String afterUpdateShark (@ModelAttribute ("Shark") Shark shark ) {
        sharkService.updateShark(shark);
        return "redirect:/getShark?id="+shark.getId();
    }




    @GetMapping ("/deleteShark")
    public String deleteShark (Model model, @RequestParam ("id") Integer id) {
        Shark shark = sharkService.getShark(id);
        sharkService.deleteShark(shark);
        return "redirect:/getAllSharks";
    }






}
