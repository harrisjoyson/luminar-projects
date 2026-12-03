
package com.luminar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.luminar.entity.Flower;
import com.luminar.service.FlowerService;

@Controller
public class FlowerController {

    @Autowired
    private FlowerService flowerService;

    // Welcome page
    @GetMapping("/")
    public String home() {
        return "welcome";
    }

    // Add flower page
    @GetMapping("/flower")
    public String flower() {
        return "flower";
    }

    // Save flower
    @PostMapping("/save-flower")
    public String insertFlower(@ModelAttribute Flower flower) {

        flowerService.saveItem(flower);

        return "redirect:/showflowers";
    }

    // Display all flowers
    @GetMapping("/showflowers")
    public String showFlowers(Model model) {

        model.addAttribute("flowers",
                flowerService.getAllFlowers());

        return "showflowers";
    }

    // Open edit page
    @GetMapping("/editflower/{id}")
    public String editFlower(@PathVariable Integer id, Model model) {

        Flower flower = flowerService.getFlowerById(id);

        if (flower == null) {
            return "redirect:/showflowers";
        }

        model.addAttribute("flower", flower);

        return "editflower";
    }

    // Update flower
    @PostMapping("/update-flower")
    public String updateFlower(@ModelAttribute Flower flower) {

        flowerService.updateFlower(flower);

        return "redirect:/showflowers";
    }

    // Delete flower
    @PostMapping("/delete-flower/{id}")
    public String deleteFlower(@PathVariable Integer id) {

        flowerService.deleteFlower(id);

        return "redirect:/showflowers";
    }
}
