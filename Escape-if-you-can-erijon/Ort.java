/**
 * Beschreiben Sie hier die Klasse Orte.
 *
 * @author Steven
 * @version 03/06/2026
 */

import java.util.*;
import java.util.stream.*;

public class Ort {
    protected String name;
    protected String etage;
    protected String lore;
    protected List<Ort>    nachbarn    = new ArrayList<>();
    protected List<String> gegenstaende = new ArrayList<>();
    public static List<String> playerInv = new ArrayList<>();
    private boolean hatShop;
    private String  special = "";       // "monster", "gegner", "shop", "fallen", "raetsel"
    private List<Shop> shopItems = new ArrayList<>();

    // --- KONSTRUKTOR ---
    public Ort(String name, String etage, String lore) {
        this.name  = name;
        this.etage = etage;
        this.lore  = lore;
    }

    // --- ITEM ADD RAUM ---
    public void itemAdd(String item) {
        this.gegenstaende.add(item);
    }

    // --- GETTER & SETTER ---
    public String getName()  { return name; }
    public String getEtage() { return etage; }
    public String getLore()  { return lore; }

    public boolean hatShop() { return hatShop; }

    public void setName(String name)       { this.name  = name; }
    public void setEtage(String etage)     { this.etage = etage; }
    public void setLore(String lore)       { this.lore  = lore; }
    public void setHatShop(boolean hatShop){ this.hatShop = hatShop; }

    public String getSpecial()           { return special; }
    public void   setSpecial(String s)   { this.special = s; }

    public List<Ort>    getNachbarn()      { return nachbarn; }
    public List<String> getGegenstaende()  { return gegenstaende; }
    public List<Shop>   getShopItems()     { return shopItems; }

    @Override
    public String toString() { return name + " (" + etage + ")"; }

    // --- CLEAR SCREEN ---
    public static void cs() {
        System.out.flush();
        System.out.print("\033[H\033[2J");
        System.out.print('');
    }

    // --- ADD NACHBAR ---
    public void addNachbar(Ort ort) {
        nachbarn.add(ort);
    }

    // --- RÄUME VERBINDEN ---
    public void verbinde(Ort anderer) {
        this.addNachbar(anderer);
        anderer.addNachbar(this);
    }

    // --- CREEPY TEXT ---
    public static void creepyText(String text) {
        for (char c : text.toCharArray()) {
            System.out.print(c);
            try { Thread.sleep(100); } catch (InterruptedException e) {}
        }
        System.out.println();
    }

    // --- PAUSE ---
    public static void pause(double sec) {
        try {
            Thread.sleep((long)(sec * 1000));
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // --- "STOP" CHECK ---
    public static String readLineOrStop(Scanner scanner) {
        String input = scanner.nextLine();
        if (input.equalsIgnoreCase("stop")) {
            System.out.println("Spiel wurde gestoppt!");
            System.exit(0);
        }
        return input;
    }

    // --- LOADING SCREEN ---
    public static void ls() {
        cs();
        int width = 20;
        for (int i = 0; i <= width; i++) {
            String bar = "█".repeat(i) + "░".repeat(width - i);
            System.out.print("\r[" + bar + "]");
            pause((Math.random() * 2) + 1);
            cs();
        }
        System.out.println(" ");
        System.out.println(" ");
        System.out.println("Fertig geladen :)");
        System.out.println(" ");
        pause(0.5);
        System.out.println("░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░░░░░░▓████████████████████████▒░░░░░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░░░▓█████▓▒░░░░░░░░░░░░░░░▒██████▒░░░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░████▒░░░░░░░░░░░░░░░░░░░░░░░░░▓███▒░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░███░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░███░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░▒██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▒██░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░▒██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░██▓░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▒░░██░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░██░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░██░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░██░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░██▒░██▓░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██▓░▒██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░██░░██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░██░░██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░██▒░██░░░░░▒▒▓███▒░░░░░░░▒███▓▒▒░░░░░██░▓██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░██░██░░██████████▒░░░░░▓██████████░░██▒██░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░████░████████████░░░░░████████████░████░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░███░▒██████████░░░░░░░██████████▒░██▒░░░░░░░░░▒░░░");
        pause(0.1);
        System.out.println("░░░▒████░░░░░░░▓█▒░░█████████░░░░░░░░░█████████░░▒█▓░░░░░░▓████░░░");
        pause(0.1);
        System.out.println("░░░██░▒██▒░░░░░██░░░░██████▓░░░░█░█░░░░███████░░░░██░░░░░███░░██░░░");
        pause(0.1);
        System.out.println("░░░██░░░██▓░░░░██░░░░░░▒▓▓░░░░▒██░██░░░░░▓▓▒░░░░░▒██░░░░███░░░██░░░");
        pause(0.1);
        System.out.println("░▓██▒░░░░████▓░░██░░░░░░░░░░░░███░███░░░░░░░░░░░░██░░█████░░░░▓██▒░");
        pause(0.1);
        System.out.println("██▓░░░░░░░░▒████████▓░░░░░░░░████░███▓░░░░░░░▒▓████████░░░░░░░░░███");
        pause(0.1);
        System.out.println("██▓▒▓███▓░░░░░░▓████████▓░░░░████░███▓░░░░▓████████▓░░░░░░████▓▓███");
        pause(0.1);
        System.out.println("░███████████▒░░░░░░███████░░░░██░░░██░░░░██████▓░░░░░░▓███████████░");
        pause(0.1);
        System.out.println("░░░░░░░░░░▓█████░░░░██▓▓░██░░░░░░░░░░░░░██░█▒██░░░▒█████▓░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░▒█████▒▒█▓█░███▓▓▒▒▒▓▒▒▓▓▓███▒███░▓█████░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░░▒████▒▓█▒▒█░█▒█░█░█▓█▒█▓░█░█████▒░░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░░░░░██░░██▓█▓█▓█▒█▒█▓█▓████░▓█▓░░░░░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░░▓████▓░▓█▓█░█▒█░█░█▒█▒███▒░██████░░░░░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░▓█████░░██░░░▒█████▓█▓█████▒░░░██░▒█████▓░░░░░░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░▒██████████▓░░░░░███░░░░░░░░░░░░░░░░░░░██▒░░░░░▓██████████▒░░░░");
        pause(0.1);
        System.out.println("░░░░██░░░▓▓▓░░░░░░▒██████▓░░░░░░░░░░░░░░░███████▒░░░░░░▓▓▒░░▒██░░░░");
        pause(0.1);
        System.out.println("░░░░▓██░░░░░░░░▓████▓░░░█████▒░░░░░░▒▓█████░░░▓████▓░░░░░░░▒██▓░░░░");
        pause(0.1);
        System.out.println("░░░░░░███░░░░████▒░░░░░░░░▓█████████████▒░░░░░░░░▒████░░░░███░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░██░░░██▒░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▓██░░░██░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░██▒▓██░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░▒██▒▓██░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░████░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░████░░░░░░░░");
        pause(0.1);
        System.out.println("░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░░");
        pause(2);
    }

    // --- BEWEGEN ---
    public static Ort bewege(Ort aktuellerOrt, Scanner scanner, List<Ort> orte) {
        while (true) {
            System.out.println("Du bist im: " + aktuellerOrt.getName());
            System.out.println("Wo willst du hin?");

            List<Ort> nachbarn = aktuellerOrt.getNachbarn();

            if (nachbarn.isEmpty()) {
                System.err.println("Softlock...");
                return aktuellerOrt;
            }

            for (int i = 0; i < nachbarn.size(); i++) {
                System.out.println((i + 1) + ". " + nachbarn.get(i).getName());
            }

            System.out.print("Wo möchtest du hin? (Nummer oder Name) ");
            System.out.flush();
            String input = readLineOrStop(scanner);

            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= nachbarn.size()) {
                    cs();
                    return nachbarn.get(choice - 1);
                } else {
                    System.err.println("Ungültige Nummer!");
                }
            } catch (NumberFormatException e) {
                for (Ort o : nachbarn) {
                    if (o.getName().equalsIgnoreCase(input)) {
                        cs();
                        return o;
                    }
                }
                System.err.println("Ungültiger Name oder Nummer!");
            }
        }
    }

    // --- SPECIAL EVENT AUSLÖSEN ---
    // Wird automatisch aufgerufen wenn der Spieler einen Raum betritt
    public static void pruefeSpecial(Ort ort, MC mc, Scanner scanner) {
        String s = ort.getSpecial().toLowerCase();
        if (s.isEmpty()) return;

        switch (s) {
            case "monster":
            case "gegner":
                cs();
                System.out.println("Ein Monster taucht auf!");
                pause(0.5);
                Monster gegner = new Monster("Unbekanntes Monster", 8, 30);
                Kampf k = new Kampf(mc, gegner, scanner);
                k.starten();
                if (mc.istTot()) {
                    System.out.println("Game Over!");
                    System.exit(0);
                }
                ort.setSpecial(""); // Event verbraucht
                break;

            case "shop":
                cs();
                Shop.shopstart(playerInv, mc);
                ort.setSpecial("");
                break;

            case "fallen":
                cs();
                int schaden = 10 + (int)(Math.random() * 11); // 10-20 Schaden
                System.out.println("Du trittst in eine Falle! " + schaden + " Schaden!");
                mc.setLp(mc.getLp() - schaden);
                System.out.println("Du hast noch " + mc.getLp() + " LP.");
                if (mc.istTot()) {
                    System.out.println("Game Over!");
                    System.exit(0);
                }
                pause(1.5);
                ort.setSpecial("");
                break;

            case "raetsel":
            case "rätsel":
                cs();
                System.out.println("Ein Rätsel blockiert deinen Weg...");
                System.out.println("(Rätsel-Logik hier einfügen)");
                pause(1.5);
                ort.setSpecial("");
                break;

            default:
                break;
        }
    }

    // --- AKTIONEN ---
    public static void aktionen(Ort aktuellerOrt, Scanner scanner, List<Ort> orte, MC mc) {

        Set<String> genutzteAktionen = new HashSet<>();
        cs();

        // Special beim Betreten des ersten Raums prüfen
        pruefeSpecial(aktuellerOrt, mc, scanner);

        while (true) {
            System.out.println("Du bist aktuell im: " + aktuellerOrt.getName());

            List<String> aktionenListe = new ArrayList<>();
            if (!genutzteAktionen.contains("lore"))
                aktionenListe.add("Lore");
            if (!genutzteAktionen.contains("etage"))
                aktionenListe.add("Etage");
            aktionenListe.add("Bewegen");
            aktionenListe.add("Inventar");
            aktionenListe.add("Status");
            if (!aktuellerOrt.getGegenstaende().isEmpty())
                aktionenListe.add("Untersuchen");
            if (aktuellerOrt.hatShop())
                aktionenListe.add("Shop");

            System.out.println("Aktionen: " + String.join(", ", aktionenListe));

            String action = readLineOrStop(scanner).toLowerCase();

            switch (action) {
                case "etage":
                    if (genutzteAktionen.contains("etage")) {
                        System.err.println("Etage wurde bereits genutzt!");
                    } else {
                        cs();
                        System.out.println("Du bist im " + aktuellerOrt.getEtage());
                        genutzteAktionen.add("etage");
                    }
                    break;

                case "lore":
                    if (genutzteAktionen.contains("lore")) {
                        System.err.println("Lore wurde bereits genutzt!");
                    } else {
                        cs();
                        System.out.println(aktuellerOrt.getLore());
                        genutzteAktionen.add("lore");
                    }
                    break;

                case "untersuchen":
                    cs();
                    List<String> items = aktuellerOrt.getGegenstaende();
                    if (items.isEmpty()) {
                        System.out.println("Dieser Raum sieht leer aus.");
                    } else {
                        System.out.println("Du siehst: " + String.join(", ", items));
                        System.out.println("Was möchtest du aufnehmen? (oder 'nichts')");
                        String wahl = readLineOrStop(scanner);
                        for (String item : new ArrayList<>(items)) {
                            if (item.equalsIgnoreCase(wahl)) {
                                playerInv.add(item);
                                mc.addItem(item);
                                aktuellerOrt.getGegenstaende().remove(item);
                            }
                        }
                    }
                    break;

                case "inventar":
                    cs();
                    mc.zeigeInventar();
                    break;

                case "status":
                    cs();
                    mc.zeigeStatus();
                    break;

                case "shop":
                    if (aktuellerOrt.hatShop()) {
                        cs();
                        Shop.shopstart(playerInv, mc);
                    } else {
                        cs();
                        System.out.println("Hier gibt es keinen Shop.");
                    }
                    break;

                case "bewegen":
                    aktuellerOrt = bewege(aktuellerOrt, scanner, orte);
                    genutzteAktionen.clear();
                    cs();
                    // Special Event im neuen Raum prüfen
                    pruefeSpecial(aktuellerOrt, mc, scanner);
                    break;

                default:
                    System.err.println("Ungültige Eingabe!");
            }
        }
    }
}
