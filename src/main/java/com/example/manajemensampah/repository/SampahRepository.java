package com.example.manajemensampah.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.manajemensampah.Sampah;

public interface SampahRepository extends MongoRepository<Sampah, String> {
}
