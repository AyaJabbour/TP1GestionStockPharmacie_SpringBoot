package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dao.CategorieRepository;
import com.example.demo.model.Categorie;

@Controller
@RequestMapping("/categories")
public class CategorieController {

    @Autowired
    private CategorieRepository categorieRepo;

    @GetMapping({"", "/"})
    public String list(Model model) {
        model.addAttribute("categories", categorieRepo.findAll());
        return "categories";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("categorie", new Categorie());
        return "form-categorie";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Categorie categorie) {
        categorieRepo.save(categorie);
        return "redirect:/categories";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("categorie", categorieRepo.findById(id).orElse(new Categorie()));
        return "form-categorie";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        categorieRepo.deleteById(id);
        return "redirect:/categories";
    }
}
