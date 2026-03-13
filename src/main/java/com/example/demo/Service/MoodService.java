package com.example.demo.Service;

import com.example.demo.model.Mood;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MoodService {

    private List<Mood> moods = new ArrayList<>();

    public void addMood(Mood mood) {
        moods.add(mood);
    }

    public List<Mood> getAllMoods() {
        return moods;
    }

    public boolean deleteMood(int id) {
        return moods.removeIf(m -> m.getId() == id);
        //For each mood 'm',
        //remove it if m.getId() == id
    }
}