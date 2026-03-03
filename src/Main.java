package tp.sport;

import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        // Prestations
        Prestation p1 = new Prestation("SAUNA", "Accès sauna", 5.0);
        Prestation p2 = new Prestation("COACH", "Séance coach", 25.0);
        Prestation p3 = new Prestation("SERVIETTE", "Location serviette", 2.0);

        // Séances
        Seance s1 = new Seance(1, "BodyPump", LocalDateTime.now().plusDays(1), 20);

        // Affichages simples
        System.out.println("=== TEST ETAPE 1 ===");
        System.out.println(p1.toString());
        System.out.println(p2.toString());
        System.out.println(p3.toString());

        System.out.println(s1.toString());

        // Test enum
        StatutReservation statut = StatutReservation.CONFIRMEE;
        System.out.println("Statut test : " + statut);
    }
}