package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
	
}
