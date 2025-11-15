package Service;

import org.sid.tpgraphql.DTO.EtudiantDTO;
import org.sid.tpgraphql.model.Etudiant;
import org.sid.tpgraphql.repositories.EtudiantRepository;
import org.sid.tpgraphql.model.DtoToEtudiant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantService {

    private final DtoToEtudiant dtoToEtudiant;
    private final EtudiantRepository etudiantRepository;

    @Autowired
    public EtudiantService(DtoToEtudiant dtoToEtudiant, EtudiantRepository etudiantRepository) {
        this.dtoToEtudiant = dtoToEtudiant;
        this.etudiantRepository = etudiantRepository;
    }

    // Récupérer tous les étudiants
    public List<Etudiant> getEtudiants() {
        return etudiantRepository.findAll();
    }

    //  Récupérer un étudiant par son ID
    public Etudiant getEtudiant(Long id) {
        return etudiantRepository.findById(id).orElse(null);
    }

    //  Ajouter un étudiant à partir d’un DTO
    public Etudiant addEtudiant(EtudiantDTO etudiantDTO) {
        Etudiant etudiant = dtoToEtudiant.toEtudiant(new Etudiant(), etudiantDTO);
        return etudiantRepository.save(etudiant);
    }

    //  Mettre à jour un étudiant existant
    public Etudiant updateEtudiant(Long id, EtudiantDTO etudiantDTO) {
        return etudiantRepository.findById(id)
                .map(existingEtudiant -> {
                    dtoToEtudiant.toEtudiant(existingEtudiant, etudiantDTO);
                    return etudiantRepository.save(existingEtudiant);
                })
                .orElse(null);
    }

    //  Supprimer un étudiant par ID
    public String deleteEtudiant(Long id) {
        return etudiantRepository.findById(id)
                .map(etudiant -> {
                    etudiantRepository.deleteById(id);
                    return String.format("L'étudiant avec l'id %s a bien été supprimé !", id);
                })
                .orElse(String.format("L'étudiant avec l'id %s n'existe pas !", id));
    }
}

