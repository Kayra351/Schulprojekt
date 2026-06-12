import java.util.*;

public class KampfAktionen {

    private MC spieler;
    private Monster feind;
    private Scanner scanner;

    // --- Heilmittel: Name (kleingeschrieben enthält) -> HP ---
    // Benutzte Bandage  +15 HP  (schwach, reicht gegen Ratte)
    // Medikamente       +30 HP  (mittel, gut gegen Betrunkenen Mann)
    // Verband           +20 HP
    // Heiltrank         +50 HP

    // --- Kampfitems: Name -> Schaden (einmalig, wird verbraucht) ---
    // Rostiges Messer        +15 Schaden
    // Zerbrochene Flasche    +10 Schaden
    // Spiegelteil (Scherbe)  +8  Schaden
    // Wurfmesser             +20 Schaden

    public KampfAktionen(MC spieler, Monster feind, Scanner scanner) {
        this.spieler = spieler;
        this.feind = feind;
        this.scanner = scanner;
        kampfStart();
    }

    private void kampfStart() {
        Ort.cs();
        System.out.println("=== KAMPF BEGINN ===");
        Ort.pause(1);
        System.out.println("Ein " + feind.getName() + " greift an!");
        Ort.pause(1.5);
        kampfSchleife();
    }

    private void kampfSchleife() {
        while (spieler.getLp() > 0 && feind.getLp() > 0) {
            zeigeStatus();

            System.out.println("\nWas möchtest du tun?");
            System.out.println("1. Kämpfen  (Schlag - 10 Schaden)");
            System.out.println("2. Inventar (Item benutzen)");
            System.out.println("3. Fliehen");
            System.out.print("> ");
            System.out.flush();

            String eingabe = Ort.readLineOrStop(scanner).toLowerCase().trim();
            boolean zugGemacht = false;

            switch (eingabe) {
                case "1":
                case "kämpfen":
                case "kampfen":
                    aktionKaempfen();
                    zugGemacht = true;
                    break;
                case "2":
                case "inventar":
                    zugGemacht = aktionInventar();
                    break;
                case "3":
                case "fliehen":
                    if (aktionFliehen()) return;
                    zugGemacht = true;
                    break;
                default:
                    System.err.println("Ungültige Eingabe! Wähle 1, 2 oder 3.");
                    Ort.pause(1);
                    continue;
            }

            if (zugGemacht && feind.getLp() > 0 && spieler.getLp() > 0) {
                feindAngriff();
            }

            Ort.pause(1);
        }

        kampfEnde();
    }

    private void zeigeStatus() {
        Ort.cs();
        System.out.println("================================");
        System.out.printf("  %-22s HP: %d%n", feind.getName(), feind.getLp());
        System.out.println("--------------------------------");
        System.out.printf("  %-22s HP: %d%n", spieler.name, spieler.getLp());
        System.out.println("================================");
    }

    private void aktionKaempfen() {
        System.out.println("\nDu setzt zum Schlag an!");
        Ort.pause(0.8);
        int schaden = 10;
        feind.setLp(Math.max(0, feind.getLp() - schaden));
        System.out.println("Du triffst " + feind.getName() + " für " + schaden + " Schaden!");
        Ort.pause(1);
    }

    private boolean aktionInventar() {
        Ort.cs();
        System.out.println("=== INVENTAR ===");

        List<String> inv = Ort.playerInv;
        if (inv.isEmpty()) {
            System.out.println("Dein Inventar ist leer.");
            Ort.pause(1.5);
            return false;
        }

        // Heilmittel und Kampfitems getrennt sammeln
        List<String> heilmittel = new ArrayList<>();
        List<String> kampfItems = new ArrayList<>();

        for (String item : inv) {
            if (heilwert(item) > 0) {
                heilmittel.add(item);
            } else if (kampfSchaden(item) > 0) {
                kampfItems.add(item);
            }
        }

        if (heilmittel.isEmpty() && kampfItems.isEmpty()) {
            System.out.println("Keine nutzbaren Items im Kampf.");
            System.out.println("Inventar: " + String.join(", ", inv));
            Ort.pause(1.5);
            return false;
        }

        // Alle nutzbaren Items in einer nummerierten Liste
        List<String> auswahl = new ArrayList<>();

        if (!heilmittel.isEmpty()) {
            System.out.println("--- Heilmittel ---");
            for (String item : heilmittel) {
                auswahl.add(item);
                System.out.printf("  %d. %-28s (+%d HP)%n",
                    auswahl.size(), item, heilwert(item));
            }
        }

        if (!kampfItems.isEmpty()) {
            System.out.println("--- Kampfitems (einmalig) ---");
            for (String item : kampfItems) {
                auswahl.add(item);
                System.out.printf("  %d. %-28s (+%d Schaden)%n",
                    auswahl.size(), item, kampfSchaden(item));
            }
        }

        System.out.println("  0. Zurück");
        System.out.print("> ");
        System.out.flush();

        String wahl = Ort.readLineOrStop(scanner).trim();

        int index;
        try {
            index = Integer.parseInt(wahl);
        } catch (NumberFormatException e) {
            // Eingabe als Itemname versuchen
            index = -1;
            for (int i = 0; i < auswahl.size(); i++) {
                if (auswahl.get(i).equalsIgnoreCase(wahl)) {
                    index = i + 1;
                    break;
                }
            }
        }

        if (index == 0) return false;

        if (index >= 1 && index <= auswahl.size()) {
            String gewaehltes = auswahl.get(index - 1);
            if (heilwert(gewaehltes) > 0) {
                benutzeHeilmittel(gewaehltes);
            } else {
                benutzeKampfItem(gewaehltes);
            }
            Ort.playerInv.remove(gewaehltes);
            return true;
        }

        System.err.println("Ungültige Auswahl!");
        Ort.pause(1);
        return false;
    }

    // Gibt Heilwert zurück (0 = kein Heilmittel)
    private int heilwert(String item) {
        String s = item.toLowerCase();
        if (s.contains("medikament"))       return 30;
        if (s.contains("benutzte bandage")) return 15;
        if (s.contains("bandage"))          return 20;
        if (s.contains("heiltrank"))        return 50;
        if (s.contains("verband"))          return 25;
        return 0;
    }

    // Gibt Kampfschaden zurück (0 = kein Kampfitem)
    private int kampfSchaden(String item) {
        String s = item.toLowerCase();
        if (s.contains("wurfmesser"))       return 10;
        if (s.contains("rostiges messer"))  return 15;
        if (s.contains("messer"))           return 20;
        if (s.contains("zerbrochene flasche")) return 10;
        if (s.contains("spiegelteil"))      return 8;
        if (s.contains("scherbe"))          return 8;
        return 0;
    }

    private void benutzeHeilmittel(String item) {
        int heilung = heilwert(item);
        int vorher = spieler.getLp();
        spieler.setLp(Math.min(100, spieler.getLp() + heilung));
        int nachher = spieler.getLp();
        System.out.println("Du benutzt " + item + "!");
        Ort.pause(0.5);
        System.out.println("HP: " + vorher + " → " + nachher + " (+" + (nachher - vorher) + ")");
        Ort.pause(1);
    }

    private void benutzeKampfItem(String item) {
        int schaden = kampfSchaden(item);
        feind.setLp(Math.max(0, feind.getLp() - schaden));
        System.out.println("Du setzt " + item + " ein!");
        Ort.pause(0.5);
        System.out.println(feind.getName() + " erleidet " + schaden + " Schaden! (Item verbraucht)");
        Ort.pause(1);
    }

    private boolean aktionFliehen() {
        System.out.println("\nDu versuchst zu fliehen...");
        Ort.pause(1);
        boolean erfolgreich = (int)(Math.random() * 2) == 0;
        if (erfolgreich) {
            System.out.println("Du bist entkommen!");
            Ort.pause(1.5);
        } else {
            System.out.println("Flucht fehlgeschlagen!");
            Ort.pause(1);
        }
        return erfolgreich;
    }

    private void feindAngriff() {
        int schaden = feind.getAttack();
        spieler.setLp(Math.max(0, spieler.getLp() - schaden));
        System.out.println(feind.getName() + " greift an und macht " + schaden + " Schaden!");
        Ort.pause(1);
    }

    private void kampfEnde() {
        Ort.cs();
        if (spieler.getLp() <= 0) {
            System.out.println("Du wurdest von " + feind.getName() + " besiegt...");
            Ort.pause(2);
            System.out.println("=== GAME OVER ===");
            Ort.pause(2);
            System.exit(0);
        } else {
            System.out.println(feind.getName() + " wurde besiegt!");
            Ort.pause(1);
            int xpGewinn = feind.getXp();
            System.out.println("Du erhältst " + xpGewinn + " XP!");
            spieler.setXp(spieler.getXp() + xpGewinn);
            Ort.pause(1.5);
        }
    }
}