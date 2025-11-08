package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dao.FournisseurRepository;
import com.example.demo.model.Fournisseur;

@Controller
@RequestMapping("/fournisseurs")
public class FournisseurController {

    @Autowired
    private FournisseurRepository fournisseurRepo;

    // 🔹 Afficher tous les fournisseurs
    @GetMapping({"", "/"})
    public String list(Model model) {
        model.addAttribute("fournisseurs", fournisseurRepo.findAll());
        return "fournisseurs";
    }

    // 🔹 Afficher le formulaire d’ajout
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("fournisseur", new Fournisseur());
        return "form-fournisseur";
    }

    // 🔹 Enregistrer un nouveau fournisseur
    @PostMapping("/save")
    public String save(@ModelAttribute Fournisseur fournisseur) {
        fournisseurRepo.save(fournisseur);
        return "redirect:/fournisseurs";
    }

    // 🔹 Formulaire de modification
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Fournisseur f = fournisseurRepo.findById(id).orElseThrow(() -> new RuntimeException("Fournisseur non trouvé"));
        model.addAttribute("fournisseur", f);
        return "form-fournisseur";
    }

    // 🔹 Supprimer un fournisseur
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        fournisseurRepo.deleteById(id);
        return "redirect:/fournisseurs";
    }
}
