package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dao.DetailProduitRepository;
import com.example.demo.model.DetailProduit;

@Controller
@RequestMapping("/details")
public class DetailProduitController {

    @Autowired
    private DetailProduitRepository detailRepo;

    // 🔹 Afficher la liste des détails
    @GetMapping({"", "/"})
    public String list(Model model) {
        model.addAttribute("details", detailRepo.findAll());
        return "details";
    }

    
    // 🔹 Enregistrer un nouveau ou modifier existant
    @PostMapping("/save")
    public String save(@ModelAttribute DetailProduit detail) {
        detailRepo.save(detail);
        return "redirect:/details";
    }

    // 🔹 Formulaire de modification
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        DetailProduit d = detailRepo.findById(id).orElseThrow(() -> new RuntimeException("Détail non trouvé"));
        model.addAttribute("detail", d);
        return "form-detail";
    }

    // 🔹 Supprimer un détail
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        detailRepo.deleteById(id);
        return "redirect:/details";
    }
}
