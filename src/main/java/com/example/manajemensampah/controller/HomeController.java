package com.example.manajemensampah.controller;

import com.example.manajemensampah.Sampah;
import com.example.manajemensampah.repository.SampahRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    private final SampahRepository sampahRepository;

    // constructor injection (WAJIB)
    public HomeController(SampahRepository sampahRepository) {
        this.sampahRepository = sampahRepository;
    }

    // LOGIN
    @GetMapping("/")
    public String login() {
        return "login";
    }

    // TAMPIL DATA
    @GetMapping("/sampah")
    public String sampah(Model model) {
        model.addAttribute("listSampah", sampahRepository.findAll());
        return "sampah";
    }

    // TAMBAH
    @PostMapping("/sampah/tambah")
    public String tambahSampah(
            @RequestParam String nama,
            @RequestParam String jenis) {

        Sampah sampah = new Sampah();
        sampah.setNama(nama);
        sampah.setJenis(jenis);

        sampahRepository.save(sampah);
        return "redirect:/sampah";
    }

    // HAPUS
    @GetMapping("/sampah/hapus/{id}")
    public String hapusSampah(@PathVariable String id) {
        sampahRepository.deleteById(id);
        return "redirect:/sampah";
    }

    // FORM EDIT
    @GetMapping("/sampah/edit/{id}")
    public String editSampah(@PathVariable String id, Model model) {
        Sampah sampah = sampahRepository.findById(id).orElse(null);
        model.addAttribute("sampah", sampah);
        return "edit-sampah";
    }

    // UPDATE
    @PostMapping("/sampah/update")
    public String updateSampah(
            @RequestParam String id,
            @RequestParam String nama,
            @RequestParam String jenis) {

        Sampah sampah = sampahRepository.findById(id).orElse(null);
        if (sampah != null) {
            sampah.setNama(nama);
            sampah.setJenis(jenis);
            sampahRepository.save(sampah);
        }

        return "redirect:/sampah";
    }
}
