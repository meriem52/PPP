package com.ppp.urgence.service;


import com.ppp.urgence.model.Matching;
import com.ppp.urgence.model.Urgence;
import com.ppp.urgence.model.Utilisateur;
import com.ppp.urgence.repository.MatchingRepository;
import com.ppp.urgence.repository.UrgenceRepository;
import com.ppp.urgence.repository.UtilisateurRepository;
import com.ppp.urgence.utils.DistanceUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MatchingService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Autowired
    private UrgenceRepository urgenceRepository;

    @Autowired
    private MatchingRepository matchingRepository;

    // Trouver le meilleur bénévole pour une urgence
    public Utilisateur findBestMatch(Urgence urgence) {
        System.out.println("Recherche pour urgence: " + urgence.getTypeUrgence());
        List<Utilisateur> volontaires = utilisateurRepository.findByDisponibleTrue();
        System.out.println("Bénévoles disponibles: " + volontaires.size());
        Utilisateur bestMatch = null;
        double bestScore = Double.MAX_VALUE;

        // Recherche du meilleur bénévole basé sur les compétences et la distance
        for (Utilisateur v : volontaires) {
            if (v.getCompetences() != null &&
                    v.getCompetences().toLowerCase().contains(urgence.getTypeUrgence().toLowerCase())) {
                double distance = DistanceUtils.calculateDistance(
                        urgence.getLatitude(), urgence.getLongitude(),
                        v.getLatitude(), v.getLongitude()
                );
                if (distance < bestScore) {
                    bestScore = distance;
                    bestMatch = v;
                }
            }
        }
        return bestMatch;
    }

    // Assignation d'un bénévole à une urgence
    public Matching assignVolunteerToUrgence(Long urgenceId) {
        Urgence urgence = urgenceRepository.findById(urgenceId)
                .orElseThrow(() -> new RuntimeException("Urgence non trouvée avec l'id : " + urgenceId));
        Utilisateur bestVolunteer = findBestMatch(urgence);

        if (bestVolunteer == null) {
            throw new RuntimeException("Aucun bénévole disponible");
        }

        Matching match = new Matching();
        match.setUrgence(urgence);
        match.setUtilisateur(bestVolunteer);
        match.setDateAffectation(java.time.LocalDateTime.now());
        match.setStatutAffectation("assigné");

        matchingRepository.save(match);
        return match;
    }
}
