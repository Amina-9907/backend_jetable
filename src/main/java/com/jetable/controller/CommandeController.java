package com.jetable.controller;

import com.jetable.exceptions.CommandeNotFoundException;
import com.jetable.exceptions.ImpossibleAjouterCommandeException;
import com.jetable.model.Commande;
import com.jetable.repository.CommandeRepository;
import org.hibernate.tool.schema.spi.CommandAcceptanceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;

public class CommandeController {

    @Autowired
    CommandeRepository commandeRepository;

    @PostMapping(value = "/commandes")
    public ResponseEntity<Commande> ajouterCommande(@RequestBody Commande commande){
        Commande nouvelleCommande= commandeRepository.save(commande);
        if(nouvelleCommande == null) throw new ImpossibleAjouterCommandeException("Impossible d'ajouter cette commande");
        return new ResponseEntity<Commande>(commande, HttpStatus.CREATED);
    }

    @GetMapping(value= "/commandes/{id}")
    public Optional<Commande> recupererUneCommande(@PathVariable int id){
        Optional<Commande> commande= commandeRepository.findById(id);
        if (!commande.isPresent()) throw new CommandeNotFoundException("Cette commande n'existe pas");
        return commande;
    }
}
