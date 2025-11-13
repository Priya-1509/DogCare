package com.dogss.pro.Repository;

import com.dogss.pro.model.Dog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DogRepository extends JpaRepository<Dog, Long> {
    List<Dog> findByBreedContainingIgnoreCase(String breed);
    List<Dog> findByAge(Integer age);
}
