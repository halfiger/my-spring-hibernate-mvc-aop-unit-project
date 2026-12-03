package com.example.controller;

import com.example.entity.Xena;
import com.example.service.XenaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class XenaController {

    private final XenaService xenaService;

    @Autowired
    public XenaController (XenaService xenaService) {
        this.xenaService = xenaService;
    }

    @GetMapping ("/getAllXenas")
    public String getAllXenas (Model model) {
        List<Xena> list = xenaService.getAllXenas();
        model.addAttribute("xenas", list);
        return "xenas";
    }

    @GetMapping ("/getXena")
    public String getXena (Model model, @RequestParam ("id") Integer id) {
        Xena xena = xenaService.getXena(id);
        model.addAttribute("xena", xena);
        return "xena";
    }

    @GetMapping ("/createXena")
    public String createXena (Model model) {
        Xena xena = new Xena();
        model.addAttribute("xena", xena);
        model.addAttribute("url", "/afterCreateXena");
        return "xena-form";
    }

    @RequestMapping ("/afterCreateXena")
    public String afterCreateXena (@ModelAttribute ("xena") Xena xena) {
        xenaService.createXena(xena);
        return "redirect:/getXena?id="+xena.getId();
    }

    @RequestMapping ("/afterUpdateXena")
    public String afterUpdateXena (@ModelAttribute ("xena") Xena xena) {
        xenaService.updateXena(xena);
        return "redirect:/getXena?id="+xena.getId();
    }


    @GetMapping ("/updateXena")
    public String createXena (Model model, @RequestParam ("id") Integer id) {
        Xena xena = xenaService.getXena(id);
        model.addAttribute("xena", xena);
        model.addAttribute("url", "/afterUpdateXena");
        return "xena-form";
    }

    @GetMapping ("/deleteXena")
    public String deleteXena (@RequestParam ("id") Integer id) {
        Xena xena = xenaService.getXena(id);
        xenaService.deleteXena(xena);
        return "redirect:/getAllXenas";
    }
}
