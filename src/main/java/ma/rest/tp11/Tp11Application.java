package ma.rest.tp11;

import ma.rest.tp11.entities.Client;
import ma.rest.tp11.entities.Compte;
import ma.rest.tp11.entities.TypeCompte;
import ma.rest.tp11.repository.ClientRepository;
import ma.rest.tp11.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

/**
 * Classe principale de l'application Spring Boot.
 * Cette application gère les clients et leurs comptes bancaires via une API REST.
 */
@SpringBootApplication
public class Tp11Application {
    /**
     * Méthode principale pour démarrer l'application Spring Boot.
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        SpringApplication.run(Tp11Application.class, args);
    }

    /**
     * Bean pour initialiser la base de données au démarrage de l'application.
     * Crée des données de test (clients et comptes) et configure l'exposition des IDs.
     *
     * @param compteRepository Repository pour gérer les comptes
     * @param clientRepository Repository pour gérer les clients
     * @param restConfiguration Configuration REST pour exposer les IDs
     * @return CommandLineRunner qui s'exécute au démarrage
     */
    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository, RepositoryRestConfiguration restConfiguration){
        return args -> {
            // Exposer les IDs dans les réponses REST
            restConfiguration.exposeIdsFor(Compte.class, Client.class);

            // Créer deux clients de test
            Client c1 = clientRepository.save(new Client(null, "Amal", "amal@example.com", null));
            Client c2 = clientRepository.save(new Client(null, "Ali", "ali@example.com", null));

            // Créer trois comptes de test avec des soldes aléatoires
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));

            System.out.println("Base de données initialisée avec 2 clients et 3 comptes");
        };
    }
}