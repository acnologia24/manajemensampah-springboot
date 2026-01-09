package com.example.manajemensampah;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "sampah")
public class Sampah {

    @Id
    private String id;

    private String nama;
    private String jenis;

    // WAJIB: constructor kosong untuk MongoDB
    public Sampah() {
    }

    // Optional: constructor helper
    public Sampah(String nama, String jenis) {
        this.nama = nama;
        this.jenis = jenis;
    }

    // ===== GETTER =====
    public String getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getJenis() {
        return jenis;
    }

    // ===== SETTER =====
    public void setId(String id) {
        this.id = id;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setJenis(String jenis) {
        this.jenis = jenis;
    }
}
