package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Vente;

public interface VenteRepository extends JpaRepository<Vente, Long> {

}
