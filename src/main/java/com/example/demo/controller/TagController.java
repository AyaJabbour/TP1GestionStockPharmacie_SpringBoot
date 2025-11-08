package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dao.TagRepository;
import com.example.demo.model.Tag;

@Controller
@RequestMapping("/tags")
public class TagController {

    @Autowired
    private TagRepository tagRepo;

    // 🔹 Afficher tous les tags
    @GetMapping({"", "/"})
    public String list(Model model) {
        model.addAttribute("tags", tagRepo.findAll());
        return "tags";
    }

    // 🔹 Formulaire d’ajout
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("tag", new Tag());
        return "form-tag";
    }

    // 🔹 Sauvegarder un tag
    @PostMapping("/save")
    public String save(@ModelAttribute Tag tag) {
        tagRepo.save(tag);
        return "redirect:/tags";
    }

    // 🔹 Modifier un tag
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Tag t = tagRepo.findById(id).orElseThrow(() -> new RuntimeException("Tag non trouvé"));
        model.addAttribute("tag", t);
        return "form-tag";
    }

    // 🔹 Supprimer un tag
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        tagRepo.deleteById(id);
        return "redirect:/tags";
    }
}
