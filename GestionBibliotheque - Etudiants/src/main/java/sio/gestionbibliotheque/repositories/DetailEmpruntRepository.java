package sio.gestionbibliotheque.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import sio.gestionbibliotheque.entities.DetailEmprunt;
import sio.gestionbibliotheque.entities.DetailEmpruntId;

import java.util.List;

@Repository
public interface DetailEmpruntRepository extends JpaRepository<DetailEmprunt, DetailEmpruntId>
{
    @Query("""
            select d from DetailEmprunt d
            join fetch d.unEmprunt e
            left join fetch e.unEtudiant
            join fetch d.unLivre l
            order by e.id, l.id
            """)
    List<DetailEmprunt> trouverHistorique();
}
