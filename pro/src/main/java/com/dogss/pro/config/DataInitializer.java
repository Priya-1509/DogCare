package com.dogss.pro.config;


import com.dogss.pro.model.Dog;
import com.dogss.pro.model.User;
import com.dogss.pro.Repository.DogRepository;
import com.dogss.pro.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository userRepository, DogRepository dogRepository, BCryptPasswordEncoder encoder) {
        return args -> {
            if(userRepository.count() == 0) {
                User admin = new User();
                admin.setUsername("admin");
                admin.setEmail("admin@example.com");
                admin.setPassword(encoder.encode("admin123"));
                userRepository.save(admin);

                User user1 = new User();
                user1.setUsername("user1");
                user1.setEmail("user1@example.com");
                user1.setPassword(encoder.encode("user123"));
                userRepository.save(user1);
            }

            if(dogRepository.count() == 0) {
                Dog d1 = new Dog();
                d1.setName("Rex");
                d1.setBreed("Labrador");
                d1.setAge(4);
                d1.setVaccinationStatus("Vaccinated");
                d1.setOwnerName("Amit");
                d1.setOwnerContact("9876543210");
                dogRepository.save(d1);

                Dog d2 = new Dog();
                d2.setName("Bella");
                d2.setBreed("Beagle");
                d2.setAge(2);
                d2.setVaccinationStatus("Not Vaccinated");
                d2.setOwnerName("Priya");
                d2.setOwnerContact("9123456780");
                dogRepository.save(d2);
            }
        };
    }
}
