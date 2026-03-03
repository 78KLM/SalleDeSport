import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Prestation sauna     = new Prestation("SAUNA",     "Accès sauna",        5.0);
        Prestation coach     = new Prestation("COACH",     "Session avec coach", 25.0);
        Prestation serviette = new Prestation("SERVIETTE", "Location serviette",  2.0);

        Seance s1 = new Seance(1, "BodyPump", LocalDateTime.now().plusDays(3),  20);
        Seance s2 = new Seance(2, "Yoga",     LocalDateTime.now().plusDays(7),  15);
        Seance s3 = new Seance(3, "Zumba",    LocalDateTime.now().minusDays(1), 25); // passée

        SalleDeSport salle = new SalleDeSport();
        salle.ajouterSeance(s1);
        salle.ajouterSeance(s2);
        salle.ajouterSeance(s3);

        Adherent alice = new Adherent(1, "Alice Martin",
                new AbonnementBasic("BASIC-001", LocalDate.now().minusMonths(1), 12, 29.99));

        Adherent bob = new Adherent(2, "Bob Dupont",
                new AbonnementPremium("PREM-001", LocalDate.now(), 6, 49.99, 3));

        salle.ajouterAdherent(alice);
        salle.ajouterAdherent(bob);

        // res Alice
        Reservation rAlice1 = alice.reserver(s1);
        rAlice1.ajouterPrestation(serviette);

        Reservation rAlice2 = alice.reserver(s3);
        rAlice2.ajouterPrestation(sauna);
        rAlice2.annuler();

        //res Bob
        Reservation rBob1 = bob.reserver(s1);
        rBob1.ajouterPrestation(coach);
        rBob1.ajouterPrestation(sauna);

        bob.reserver(s2);

        System.out.println(" Adhérents & Abonnements");
        System.out.println(alice);
        System.out.println(bob);

        System.out.println("\n Réservations futures d'Alice");
        List<Reservation> futuresAlice = alice.reservationsFutures();
        if (futuresAlice.isEmpty()) System.out.println("Aucune.");
        else futuresAlice.forEach(System.out::println);

        System.out.println("\n Adhérents avec accès sauna");
        salle.adherentsAvecSauna()
                .forEach(a -> System.out.println("- " + a.getNom()));

        System.out.println("\n Chiffre d'affaires prestations");
        System.out.println("Chiffre d'affaires : " + salle.chiffreAffairesPrestations() + "€");

        // Bonus
        System.out.println("\n Recherche d'un adhérent inexistant");
        try {
            salle.trouverAdherent(99);
        } catch (AdherentIntrouvableException e) {
            System.out.println("Erreur capturée → " + e.getMessage());
        }
    }
}
