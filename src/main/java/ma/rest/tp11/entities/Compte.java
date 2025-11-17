package ma.rest.tp11.entities;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.*;
import java.util.Date;

/**
 * Entité représentant un compte bancaire.
 * Cette classe contient les informations d'un compte bancaire (solde, date de création, type, etc.)
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    /** Identifiant unique du compte, généré automatiquement */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Solde actuel du compte */
    private double solde;

    /** Date de création du compte */
    @Temporal(TemporalType.DATE)
    private Date dateCreation;

    /** Type du compte (COURANT ou EPARGNE) */
    @Enumerated(EnumType.STRING)
    private TypeCompte type;

    /** Client propriétaire du compte (relation many-to-one) */
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}