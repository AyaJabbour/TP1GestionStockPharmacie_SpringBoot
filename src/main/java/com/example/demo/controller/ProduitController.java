package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dao.CategorieRepository;
import com.example.demo.dao.DetailProduitRepository;
import com.example.demo.dao.FournisseurRepository;
import com.example.demo.dao.ProduitRepository;
import com.example.demo.dao.TagRepository;
import com.example.demo.dao.VenteRepository;
import com.example.demo.model.DetailProduit;
import com.example.demo.model.Produit;
import com.example.demo.model.Tag;
import com.example.demo.model.Vente;

import java.util.ArrayList;
import java.util.List;


@Controller
@RequestMapping("/produits")
public class ProduitController {

    @Autowired
    private ProduitRepository produitRepo;
    @Autowired
    private VenteRepository venteRepo;
    @Autowired
    private CategorieRepository categorieRepo;
    @Autowired
    private FournisseurRepository fournisseurRepo;
    @Autowired
    private TagRepository tagRepo;
    @Autowired
    private DetailProduitRepository detailRepo;

    @GetMapping({"", "/"})
    public String listProduits(Model model) {
        model.addAttribute("produits", produitRepo.findAll());
        return "produits";
    }

    @GetMapping("/new")
    public String newProduitForm(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("categories", categorieRepo.findAll());
        model.addAttribute("fournisseurs", fournisseurRepo.findAll());
        model.addAttribute("tags", tagRepo.findAll());
        return "form-produit";
    }

    @GetMapping("/edit/{id}")
    public String editProduitForm(@PathVariable Long id, Model model) {
        Produit p = produitRepo.findById(id).orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        model.addAttribute("produit", p);
        model.addAttribute("categories", categorieRepo.findAll());
        model.addAttribute("fournisseurs", fournisseurRepo.findAll());
        model.addAttribute("tags", tagRepo.findAll());
        return "form-produit";
    }

    @PostMapping("/save")
    public String saveProduit(
            @ModelAttribute Produit produit,
            @RequestParam(required = false) Long categorieId,
            @RequestParam(required = false) Long fournisseurId,
            @RequestParam(required = false) Long detailId, // optional if editing existing detail
            @RequestParam(required = false, name = "tagIds") List<Long> tagIds,
            @RequestParam(required = false) String fabricant,
            @RequestParam(required = false) String paysOrigine,
            @RequestParam(required = false) String composition,
            @RequestParam(required = false) String dosage,
            @RequestParam(required = false) String indications
    ) {
        // bind categorie
        if (categorieId != null) {
            categorieRepo.findById(categorieId).ifPresent(produit::setCategorie);
        } else {
            produit.setCategorie(null);
        }

        // bind fournisseur
        if (fournisseurId != null) {
            fournisseurRepo.findById(fournisseurId).ifPresent(produit::setFournisseur);
        } else {
            produit.setFournisseur(null);
        }

        // handle detailProduit (create or update)
        DetailProduit detail;
        if (produit.getDetailProduit() != null && produit.getDetailProduit().getId() != null) {
            // existing detail
            detail = detailRepo.findById(produit.getDetailProduit().getId()).orElse(new DetailProduit());
        } else {
            detail = new DetailProduit();
        }
        detail.setFabricant(fabricant);
        detail.setPaysOrigine(paysOrigine);
        detail.setComposition(composition);
        detail.setDosage(dosage);
        detail.setIndications(indications);
        // save detail first so it has id if new
        detail = detailRepo.save(detail);
        produit.setDetailProduit(detail);

        // tags
        List<Tag> tags = new ArrayList<>();
        if (tagIds != null) {
            for (Long tid : tagIds) {
                tagRepo.findById(tid).ifPresent(tags::add);
            }
        }
        produit.setTags(tags);

        // ensure date binding (if string from form)
        // save produit
        produitRepo.save(produit);
        return "redirect:/produits";
    }

    @GetMapping("/delete/{id}")
    public String deleteProduit(@PathVariable Long id) {
        // optional: remove relation with detail before deleting
        produitRepo.deleteById(id);
        return "redirect:/produits";
    }

    @GetMapping("/{id}")
    public String viewProduit(@PathVariable Long id, Model model) {
        Produit p = produitRepo.findById(id).orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        model.addAttribute("produit", p);
        return "produit-view";
    }
    
 // Endpoint consultation publique
    @GetMapping("/consultation")
    public String consultationProduits(Model model) {
        // On récupère tous les produits disponibles (ou avec filtre si nécessaire)
        List<Produit> produits = produitRepo.findAll();
        model.addAttribute("produits", produits);
        return "produits-consultation"; // une page Thymeleaf dédiée à la consultation
    }

    // Consultation d'un produit spécifique
    @GetMapping("/consultation/{id}")
    public String consultationProduit(@PathVariable Long id, Model model) {
        Produit p = produitRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
        model.addAttribute("produit", p);
        return "produit-consultation-view"; // page Thymeleaf pour voir le produit
    }
    
}
