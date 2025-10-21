package com.smc.menu.controller;

import com.smc.menu.entity.Meal;
import com.smc.menu.service.MealService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meals")
public class MealController {

    private final MealService service;

    public MealController(MealService service) {
        this.service = service;
    }

    @GetMapping
    public List<Meal> getAll() {
        return service.getAll();
    }

    @PostMapping
    public Meal addMeal(@RequestBody Meal meal) {
        return service.addMeal(meal);
    }
}
