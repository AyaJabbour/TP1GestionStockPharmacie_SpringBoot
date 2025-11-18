//package com.example.demo.service;
//
//import java.util.Set;
//
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//import com.example.demo.dao.RoleRepository;
//import com.example.demo.dao.UserRepository;
//import com.example.demo.model.Role;
//import com.example.demo.model.User;
//
//@Configuration
//public class DataInit {
//
//@Bean
//CommandLineRunner init(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder encoder) {
//    return args -> {
//        // Création des rôles
//        Role roleAdmin = new Role();
//        roleAdmin.setName("ADMIN");
//
//        Role rolePharmacien = new Role();
//        rolePharmacien.setName("PHARMACIEN");
//
//        Role roleCaissier = new Role();
//        roleCaissier.setName("CAISSIER");
//        
//        Role roleClient = new Role();
//        roleCaissier.setName("CLIENT");
//
//        roleRepo.save(roleAdmin);
//        roleRepo.save(rolePharmacien);
//        roleRepo.save(roleCaissier);
//        roleRepo.save(roleClient);
//
//        // Création des utilisateurs
//        User admin = new User();
//        admin.setUsername("admin");
//        admin.setPassword(encoder.encode("admin123"));
//        admin.setRoles(Set.of(roleAdmin));
//
//        User pharma = new User();
//        pharma.setUsername("pharma");
//        pharma.setPassword(encoder.encode("pharma123"));
//        pharma.setRoles(Set.of(rolePharmacien));
//
//        User caisse = new User();
//        caisse.setUsername("caisse");
//        caisse.setPassword(encoder.encode("caisse123"));
//        caisse.setRoles(Set.of(roleCaissier));
//        
//        User client = new User();
//        client.setUsername("client");
//        client.setPassword(encoder.encode("client123"));
//        client.setRoles(Set.of(roleClient));
//
//
//        userRepo.save(admin);
//        userRepo.save(pharma);
//        userRepo.save(caisse);
//        userRepo.save(client);
//    };
//}
//}
//
