package com.example.demo.controller;


import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.DetailProduitRepository;
import com.example.demo.model.DetailProduit;

@RestController
@RequestMapping("/api/detailproduits")
public class DetailProduitRestController {

    private final DetailProduitRepository repo;

    public DetailProduitRestController(DetailProduitRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<DetailProduit> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<DetailProduit> getOne(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<DetailProduit> create(@RequestBody DetailProduit d) {
        DetailProduit saved = repo.save(d);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DetailProduit> update(@PathVariable Long id, @RequestBody DetailProduit d) {
        return repo.findById(id).map(existing -> {
            d.setId(existing.getId());
            DetailProduit saved = repo.save(d);
            return ResponseEntity.ok(saved);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
