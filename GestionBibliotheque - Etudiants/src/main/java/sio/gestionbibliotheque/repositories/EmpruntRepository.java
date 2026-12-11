package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.entities.Emprunt;
import sio.gestionbibliotheque.entities.Etudiant;

@Repository
public interface EmpruntRepository extends JpaRepository<Emprunt, Integer>
{
    long countByUnEtudiant(Etudiant etudiant);
}
