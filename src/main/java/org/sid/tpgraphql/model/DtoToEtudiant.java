package org.sid.tpgraphql.model;

import org.sid.tpgraphql.DTO.EtudiantDTO;
import org.sid.tpgraphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class DtoToEtudiant {
    @Autowired
    CentreRepository centreRepository;

    public Etudiant toEtudiant(Etudiant et, EtudiantDTO dto) {
        Centre centre =
                centreRepository.findById(dto.centreId()).orElse(null);
        if (dto != null) {
            et.setNom(dto.nom());
            et.setPrenom(dto.prenom());
            et.setGenre(dto.genre());
            et.setCentre(centre);
        }
        return et;
    }
}
