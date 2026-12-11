package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.entities.Categorie;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Integer>
{

}
