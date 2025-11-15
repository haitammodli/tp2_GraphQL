package org.sid.tpgraphql.DTO;

import lombok.Data;
import org.sid.tpgraphql.enums.Genre;

import java.util.List;

@Data
public class CentreDTO {
        String nom;
        String adresse;
        List<EtudiantDTO> etudiants;
}

