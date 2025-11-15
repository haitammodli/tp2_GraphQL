package Service;

import org.sid.tpgraphql.DTO.CentreDTO;
import org.sid.tpgraphql.model.Centre;
import org.sid.tpgraphql.repositories.CentreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CentreService {

    @Autowired
    private CentreRepository centreRepository;

    //  Récupérer tous les centres
    public List<Centre> getCentres() {
        return centreRepository.findAll();
    }

    //  Récupérer un centre par son ID
    public Centre getCentre(Long id) {
        return centreRepository.findById(id).orElse(null);
    }

    //  Ajouter un centre à partir d’un DTO
    public Centre addCentre(CentreDTO centreDTO) {
        Centre centre = new Centre();
        centre.setNom(centreDTO.getNom());
        centre.setAdresse(centreDTO.getAdresse());
        // La liste d'étudiants n'est pas définie ici pour éviter les boucles
        return centreRepository.save(centre);
    }

    //  Mettre à jour un centre existant
    public Centre updateCentre(Long id, CentreDTO centreDTO) {
        return centreRepository.findById(id)
                .map(existingCentre -> {
                    if (centreDTO.getNom() != null) {
                        existingCentre.setNom(centreDTO.getNom());
                    }
                    if (centreDTO.getAdresse() != null) {
                        existingCentre.setAdresse(centreDTO.getAdresse());
                    }
                    return centreRepository.save(existingCentre);
                })
                .orElse(null);
    }

    //  Supprimer un centre par ID
    public String deleteCentre(Long id) {
        return centreRepository.findById(id)
                .map(centre -> {
                    centreRepository.deleteById(id);
                    return String.format("Le centre avec l'id %s a bien été supprimé !", id);
                })
                .orElse(String.format("Le centre avec l'id %s n'existe pas !", id));
    }
}
