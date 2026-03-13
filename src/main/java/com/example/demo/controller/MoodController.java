package com.example.demo.controller;

import com.example.demo.model.Mood;
import com.example.demo.Service.MoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/moods")
public class MoodController {

    @Autowired
    private MoodService moodService;

    @PostMapping
    public String addMood(@RequestBody Mood mood) {
        moodService.addMood(mood);
        return "Mood added successfully";
    }

    @GetMapping
    public List<Mood> getAllMoods() {
        return moodService.getAllMoods();
    }

    @DeleteMapping("/{id}")
    public String deleteMood(@PathVariable int id) {
        boolean deleted = moodService.deleteMood(id);

        if (!deleted) {
            return "Mood not found";
        }

        return "Mood deleted successfully";
    }
}