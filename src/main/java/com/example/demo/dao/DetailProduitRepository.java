package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.DetailProduit;

public interface DetailProduitRepository extends JpaRepository<DetailProduit, Long> {
	
}
