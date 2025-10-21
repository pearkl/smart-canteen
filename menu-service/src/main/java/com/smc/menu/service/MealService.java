package com.smc.menu.service;

import com.smc.menu.entity.Meal;
import com.smc.menu.repository.MealRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MealService {
    private final MealRepository repo;

    public MealService(MealRepository repo) {
        this.repo = repo;
    }

    public List<Meal> getAll() {
        return repo.findAll();
    }

    public Meal addMeal(Meal meal) {
        return repo.save(meal);
    }
}
