package com.example.caloriesBurnedCalorie.services;

import com.example.caloriesBurnedCalorie.dto.UserDTO;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserCache {
    private final Map<Long, UserDTO> cache = new ConcurrentHashMap<>();

    public void put(UserDTO user) {
        cache.put(user.getUserId(), user);
    }

    public UserDTO get(Long id) {
        return cache.get(id);
    }
}
