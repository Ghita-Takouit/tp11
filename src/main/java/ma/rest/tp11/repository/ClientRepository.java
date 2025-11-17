package ma.rest.tp11.repository;

import ma.rest.tp11.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

/**
 * Repository pour la gestion des clients.
 * Cette interface fournit toutes les opérations CRUD pour l'entité Client
 * et expose automatiquement les endpoints REST grâce à @RepositoryRestResource.
 */
@RepositoryRestResource
public interface ClientRepository extends JpaRepository<Client, Long> {
}

