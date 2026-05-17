package com.testTask.CityList.controller;

import com.testTask.CityList.Service.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/city")
@RequiredArgsConstructor
public class CityController {
    private final CityService service;

    @PostMapping("/create")
    public String createCity(@RequestParam String name,
                             @RequestParam String url){
        service.createNewCity(name,url);
        return "redirect:/city/all";
    }
    @GetMapping("/all")
    public String getAllCity(Model model){
        model.addAttribute("cities", service.findAll());
        return "all";
    }
    @GetMapping("/find")
    public String findCityByName(@RequestParam String name,Model model){
        model.addAttribute("city", service.findByName(name));
        return "findCity";
    }
    @PostMapping("/update")
    public String updateCity(@RequestParam String oldName,
                             @RequestParam String newName,
                             @RequestParam String url){
        service.updateByName(oldName,newName,url);
        return "redirect:/city/all";
    }
    @PostMapping("/delete")
    public String deletCityByName(@RequestParam String name){
        service.deleteCityByName(name);
        return "redirect:/city/all";
    }
}
