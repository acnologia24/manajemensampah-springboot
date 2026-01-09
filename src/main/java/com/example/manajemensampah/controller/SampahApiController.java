package com.example.manajemensampah.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.manajemensampah.Sampah;
import com.example.manajemensampah.repository.SampahRepository;

@RestController
@RequestMapping("/api/sampah")
public class SampahApiController {

    @Autowired
    private SampahRepository sampahRepository;

    @GetMapping
    public List<Sampah> getAllSampah() {
        return sampahRepository.findAll();
    }

    @PostMapping
    public Sampah createSampah(@RequestBody Sampah sampah) {
        return sampahRepository.save(sampah);
    }
}
