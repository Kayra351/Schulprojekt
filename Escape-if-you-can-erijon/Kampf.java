import java.util.*;

/**
 * Kampf - Verbindet MC, Monster, Messer und Wurfmesser zu einem Kampfsystem.
 *
 * Benutzung:
 *   Monster gegner = new Monster("Zombie", 8, 30);
 *   Kampf k = new Kampf(mc, gegner, scanner);
 *   k.starten();
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Kampf
{
    private MC      spieler;
    private Monster monster;
    private Scanner scanner;

    public Kampf(MC pSpieler, Monster pMonster, Scanner pScanner)
    {
        spieler = pSpieler;
        monster = pMonster;
        scanner = pScanner;
    }

    // --- KAMPF STARTEN ---
    public void starten()
    {
        System.out.println("=== KAMPF BEGINNT ===");
        System.out.println("Du kämpfst gegen: " + monster.getName() +
                           " (LP: " + monster.getLp() + " | Angriff: " + monster.getAttack() + ")");
        System.out.println();

        while (!spieler.istTot() && !monster.istBesiegt())
        {
            zeigeKampfStatus();
            spielerZug();

            if (!monster.istBesiegt())
                monsterZug();
        }

        kampfEnde();
    }

    // --- SPIELER ZUG ---
    private void spielerZug()
    {
        System.out.println("\nDeine Aktionen:");

        List<String> optionen = new ArrayList<>();
        optionen.add("Angreifen (Fäuste)");
        if (spieler.ausgeruestetesMesser != null && !spieler.ausgeruestetesMesser.istKaputt())
            optionen.add("Messer benutzen (" + spieler.ausgeruestetesMesser.getName() + ")");
        if (spieler.ausgeruestesWurfmesser != null && !spieler.ausgeruestesWurfmesser.istLeer())
            optionen.add("Wurfmesser werfen (" + spieler.ausgeruestesWurfmesser.getAnzahl() + " übrig)");
        optionen.add("Heilen (+20 LP)");
        optionen.add("Status");

        for (int i = 0; i < optionen.size(); i++)
            System.out.println((i + 1) + ". " + optionen.get(i));

        System.out.print("Wahl: ");
        String eingabe = scanner.nextLine().trim();

        int wahl = -1;
        try { wahl = Integer.parseInt(eingabe); } catch (NumberFormatException e) {}

        if (wahl == 1)
        {
            // Faustkampf
            int schaden = spieler.angriff;
            monster.setLp(monster.getLp() - schaden);
            System.out.println("Du schlägst " + monster.getName() + " mit den Fäusten für " + schaden + " Schaden!");
            System.out.println(monster.getName() + " hat noch " + monster.getLp() + " LP.");
        }
        else if (wahl == 2 && spieler.ausgeruestetesMesser != null && !spieler.ausgeruestetesMesser.istKaputt())
        {
            spieler.ausgeruestetesMesser.angreifen(monster);
        }
        else if (wahl == 3 && spieler.ausgeruestesWurfmesser != null && !spieler.ausgeruestesWurfmesser.istLeer())
        {
            spieler.ausgeruestesWurfmesser.werfen(monster);
        }
        else if (eingabe.equals(String.valueOf(optionen.size() - 1)) || eingabe.equalsIgnoreCase("heilen"))
        {
            spieler.heilen(20);
        }
        else if (eingabe.equalsIgnoreCase("status"))
        {
            spieler.zeigeStatus();
        }
        else
        {
            System.out.println("Ungültige Eingabe - du verlierst deinen Zug!");
        }
    }

    // --- MONSTER ZUG ---
    private void monsterZug()
    {
        System.out.println();
        monster.angreifen(spieler);
    }

    // --- STATUS ANZEIGE IM KAMPF ---
    private void zeigeKampfStatus()
    {
        System.out.println("\n--- KAMPFSTATUS ---");
        System.out.println(spieler.getName() + ": " + spieler.getLp() + " LP");
        System.out.println(monster.getName() + ": " + monster.getLp() + " LP");
        System.out.println("-------------------");
    }

    // --- KAMPF ENDE ---
    private void kampfEnde()
    {
        System.out.println();
        if (monster.istBesiegt())
        {
            System.out.println("*** " + monster.getName() + " wurde besiegt! ***");
            spieler.xpErnten(monster.getXp());
        }
        else
        {
            System.out.println("*** Du wurdest besiegt... ***");
        }
        System.out.println("=== KAMPF ENDE ===");
    }
}
