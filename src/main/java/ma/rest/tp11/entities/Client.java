package ma.rest.tp11.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.*;
import java.util.List;

/**
 * Entité représentant un client bancaire.
 * Cette classe permet de gérer les informations des clients et leurs comptes associés.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {
    /** Identifiant unique du client, généré automatiquement */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Nom du client */
    private String nom;

    /** Adresse email du client */
    private String email;

    /** Liste des comptes bancaires appartenant à ce client (chargement immédiat) */
    @OneToMany(mappedBy = "client", fetch = FetchType.EAGER)
    private List<Compte> comptes;
}
