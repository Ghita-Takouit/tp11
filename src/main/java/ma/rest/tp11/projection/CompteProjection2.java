package ma.rest.tp11.projection;

import ma.rest.tp11.entities.Compte;
import ma.rest.tp11.entities.TypeCompte;
import org.springframework.data.rest.core.config.Projection;

/**
 * Projection pour l'entité Compte (vue mobile).
 * Cette projection expose uniquement le solde et le type du compte,
 * adaptée pour une utilisation sur mobile avec des données minimales.
 */
@Projection(name = "mobile", types = Compte.class)
public interface CompteProjection2 {
    /** Retourne le solde du compte */
    double getSolde();

    /** Retourne le type du compte */
    TypeCompte getType();
}

