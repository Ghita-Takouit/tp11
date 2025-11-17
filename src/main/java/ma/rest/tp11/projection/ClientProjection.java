package ma.rest.tp11.projection;

import ma.rest.tp11.entities.Client;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection pour l'entité Client.
 * Cette projection permet d'exposer uniquement les détails de base du client
 * (nom et email) sans inclure la liste des comptes.
 */
@Projection(name = "clientDetails", types = Client.class)
public interface ClientProjection {
    /** Retourne le nom du client */
    public String getNom();

    /** Retourne l'email du client */
    public String getEmail();
}

