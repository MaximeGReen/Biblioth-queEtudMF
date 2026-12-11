package sio.gestionbibliotheque.repositories;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.gestionbibliotheque.entities.Livre;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Integer>
{
    @Query("""
            select l from Livre l
            left join fetch l.unAuteur
            left join fetch l.uneCategorie
            order by l.id
            """)
    List<Livre> trouverTousAvecAuteurEtCategorie();

    @Query("""
            select l from Livre l
            where l.id not in (
                select d.id.numLivre from DetailEmprunt d
                where d.unEmprunt.dateRetour is null
                   or d.unEmprunt.dateRetour > :aujourdhui
            )
            order by l.id
            """)
    List<Livre> trouverDisponibles(@Param("aujourdhui") LocalDate aujourdhui);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<Livre> findByIdInOrderByIdAsc(List<Integer> ids);
}
