package com.dogss.pro.Controller;

import com.dogss.pro.model.Dog;
import com.dogss.pro.Repository.DogRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/dogs")
public class DogController {

    private final DogRepository dogRepository;

    public DogController(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }

    @GetMapping("/" )
    public String listDogs(Model model, @RequestParam(required = false) String breed, @RequestParam(required = false) Integer age) {
        List<Dog> dogs;
        if (breed != null && !breed.isEmpty()) {
            dogs = dogRepository.findByBreedContainingIgnoreCase(breed);
        } else if (age != null) {
            dogs = dogRepository.findByAge(age);
        } else {
            dogs = dogRepository.findAll();
        }
        model.addAttribute("dogs", dogs);
        model.addAttribute("breed", breed == null ? "" : breed);
        model.addAttribute("age", age == null ? "" : age);
        return "dogs/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dog", new Dog());
        return "dogs/form";
    }

    @PostMapping("/save")
    public String saveDog(@ModelAttribute Dog dog) {
        dogRepository.save(dog);
        return "redirect:/dogs/";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Optional<Dog> opt = dogRepository.findById(id);
        if (opt.isPresent()) {
            model.addAttribute("dog", opt.get());
            return "dogs/form";
        } else {
            return "redirect:/dogs/";
        }
    }

    @GetMapping("/delete/{id}")
    public String deleteDog(@PathVariable Long id) {
        dogRepository.deleteById(id);
        return "redirect:/dogs/";
    }

    @GetMapping("/view/{id}")
    public String viewDog(@PathVariable Long id, Model model) {
        Optional<Dog> opt = dogRepository.findById(id);
        if (opt.isPresent()) {
            model.addAttribute("dog", opt.get());
            return "dogs/view";
        } else {
            return "redirect:/dogs/";
        }
    }
}
