package com.ppp.urgence.controller;


import com.ppp.urgence.model.Matching;
import com.ppp.urgence.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/matching")
public class MatchingController {

    @Autowired
    private MatchingService matchingService;

    // API pour assigner un bénévole à une urgence
    @PostMapping("/{urgenceId}/match")
    public ResponseEntity<Matching> match(@PathVariable Long urgenceId) {
        Matching matching = matchingService.assignVolunteerToUrgence(urgenceId);
        return ResponseEntity.ok(matching);
    }
}
