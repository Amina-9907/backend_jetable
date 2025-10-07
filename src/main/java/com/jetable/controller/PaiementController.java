package com.jetable.controller;

import com.jetable.exceptions.PaiementExistantException;
import com.jetable.model.Paiement;
import com.jetable.repository.PaiementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class PaiementController {

    @Autowired
    PaiementRepository paiementRepository;

    @PostMapping(value = "/paiement")
    public ResponseEntity<Paiement> payerUneCommande(@RequestBody Paiement paiement){

        Paiement paiementExistant= paiementRepository.findByidCommande(paiement.getIdCommande());
        if (paiementExistant != null) throw new PaiementExistantException("Cette commande est dèjà payée");

        Paiement nouveauPaiement = paiementRepository.save(paiement);

        if (nouveauPaiement == null) throw new PaiementExistantException("Erreur, impossible d'ètablir le paiement, rééssayez plus tard");

        return new ResponseEntity<Paiement>(nouveauPaiement, HttpStatus.CREATED);
    }
}
