package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.dao.ProduitRepository;
import com.example.demo.dao.VenteRepository;
import com.example.demo.model.Vente;

@Controller
@RequestMapping("/vente")
public class VenteController {

    @Autowired
    private VenteRepository venteRepo;
    @Autowired
    private ProduitRepository produitRepo;

    // Créer une nouvelle vente -> seulement PHARMACIEN
    @GetMapping("/nouvelle")
    @PreAuthorize("hasRole('PHARMACIEN')")
    public String newVenteForm(Model model) {
        model.addAttribute("vente", new Vente());
        model.addAttribute("produits", produitRepo.findAll());
        return "vente-form";
    }

    @PostMapping("/save")
    @PreAuthorize("hasRole('PHARMACIEN')")
    public String saveVente(@ModelAttribute Vente vente) {
        venteRepo.save(vente);
        return "redirect:/vente/liste";
    }

    // Lister toutes les ventes -> PHARMACIEN et CAISSIER
    @GetMapping("/liste")
    @PreAuthorize("hasAnyRole('PHARMACIEN', 'CAISSIER')")
    public String listVentes(Model model) {
        model.addAttribute("ventes", venteRepo.findAll());
        return "vente-liste";
    }
    
    
    
}
