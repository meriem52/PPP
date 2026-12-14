package com.ppp.urgence.repository;


import com.ppp.urgence.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    // Recherche des utilisateurs en fonction de leur disponibilité
    List<Utilisateur> findByDisponibleTrue();
}