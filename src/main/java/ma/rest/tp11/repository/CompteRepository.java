package ma.rest.tp11.repository;

import ma.rest.tp11.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Repository pour la gestion des comptes bancaires.
 * Cette interface fournit toutes les opérations CRUD pour l'entité Compte
 * et expose les endpoints REST avec le chemin personnalisé "comptes".
 */
@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes", itemResourceRel = "compte")
public interface CompteRepository extends JpaRepository<Compte, Long> {
}