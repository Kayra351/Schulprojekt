/**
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
    protected List<Ort> nachbarn = new ArrayList<>();
    protected List<String> gegenstaende = new ArrayList<>();
    public static List<String> playerInv = new ArrayList<>();
    private boolean hatShop;
    private List<Shop> shopItems = new ArrayList<>();
    
    //private String gegner;
    //private String gegenstande;
    
    // --- ATTRIBUTE ---
    public Ort(String name, String etage, String lore) {
        this.name = name;
        this.etage = etage;
        this.lore = lore;
    }
    
    // --- ITEM ADD RAUM ---
    public void itemAdd(String item) {
        this.gegenstaende.add(item);
    }
    
    // --- GETTER & SETTER ---
    public String getName() {
        return name;
    }
    
    public String getEtage() {
        return etage;
    }
    
    public String getLore() {
        return lore;
    }

    public boolean hatShop() {
        return hatShop;
    }
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public void setEtage(String etage) {
        this.etage = etage;
    }
    
    public void setLore (String lore) {
        this.lore = lore;
    }

    public void setHatShop(boolean hatShop) {
        this.hatShop = hatShop;
    }
    
    public List<Ort> getNachbarn()  { 
        return nachbarn; 
    }
    
    public List<String> getGegenstaende() {
        return gegenstaende;
    }

    public List<Shop> getShopItems() {
        return shopItems;
    }
    
    // --- ... ---
    @Override
    public String toString() {
        return name + " (" + etage + ")";
    }
    
    // --- CLEAR SCREEN ---
    public static void cs() {
        System.out.flush();
        System.out.print("\033[H\033[2J");
        System.out.print('\u000c');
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
            try { 
                Thread.sleep(100);
            } catch (InterruptedException e) { 
                // Nichts tun, einfach ignorieren 
            } 
        } 
        System.out.println(); // Zeilenumbruch am Ende 
    }
    
    // --- PAUSE ---
    public static void pause(double sec) {
        try {
            Thread.sleep((long)(sec * 1000)); // <- Keine ms Angaben möglich!
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    // --- "STOP" CHECK ---
    public static String readLineOrStop(Scanner scanner) {
        String input = scanner.nextLine();
        if(input.equalsIgnoreCase("stop")) {
            System.out.println("Spiel wurde gestoppt!");
            System.exit(0); // Programm sofort beenden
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
            pause((Math.random() *2 )+1);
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

            // Nummeriere alle Nachbarräume
            for (int i = 0; i < nachbarn.size(); i++) {
                System.out.println((i + 1) + ". " + nachbarn.get(i).getName());
            }
            
            System.out.print("Wo möchtest du hin? (Nummer oder Name) ");
            System.out.flush();
            String input = readLineOrStop(scanner);

            // Versuche als Nummer
            try {
                int choice = Integer.parseInt(input);
                if (choice >= 1 && choice <= nachbarn.size()) {
                    cs();
                    return nachbarn.get(choice - 1);
                } else {
                    System.err.println("Ungültige Nummer!");
                }
            } catch (NumberFormatException e) {
                // Versuche als Name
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
    
    // --- AKTIONEN ---
    public static void aktionen(Ort aktuellerOrt, Scanner scanner, List<Ort> orte, MC mc) {

        // Set, um genutzte Aktionen zu speichern
        Set<String> genutzteAktionen = new HashSet<>();
        cs();
        
        boolean shopVerfuegbar = aktuellerOrt.hatShop();
                         
        while (true) {
            System.out.println("Du bist aktuell im: " + aktuellerOrt.getName());
            
            List<String> aktionenListe = new ArrayList<>();
            if (!genutzteAktionen.contains("lore"))
            {
                aktionenListe.add("Lore");
            }
            
            if (!genutzteAktionen.contains("etage"))
            {
                aktionenListe.add("Etage");
            }
            aktionenListe.add("Bewegen");
            aktionenListe.add("Inventar");
            aktionenListe.add("Kämpfen");
            if (!aktuellerOrt.getGegenstaende().isEmpty()) {
                aktionenListe.add("Untersuchen");
            }
            
            if (aktuellerOrt.hatShop()) {
                aktionenListe.add("Shop");
            }          
    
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
                        System.out.println("Dieser Raum sieht leer aus");
                    } else {
                        System.out.println("Du siehst: " + String.join(", ", items));
                        System.out.println("Was möchtest du aufnehmen? (oder 'nichts')");
                        String wahl = readLineOrStop(scanner);
                        for (String item : new ArrayList<>(items)) {
                            if (item.equalsIgnoreCase(wahl)) {
                                playerInv.add(item);
                                aktuellerOrt.getGegenstaende().remove(item);
                                System.out.println(item + " wurde eingesteckt");
                            }
                        }
                    }
                    break;
                    
                case "inventar":
                    cs();
                    if (playerInv.isEmpty()) {
                        System.out.println("Dein Inventar ist leer.");
                    } else {
                        System.out.println("Dein Inventar: " + String.join(", ", playerInv));
                    }
                    break;
                    
                case "shop":
                    if (shopVerfuegbar) {
                        cs();
                        Shop.shopstart(playerInv, mc);
                    } else {
                        cs();
                        System.out.println("Siehst du schon Sachen? Hier gibt es keinen Shop");
                    }
                    break;
                case "bewegen":
                    aktuellerOrt = bewege(aktuellerOrt, scanner, orte);
                    genutzteAktionen.clear();
                    break;
                    
                    case "kämpfen":
    cs();
    Monster gegner = Monster.erstelleSchwach(); // oder erstelleMittel()
    new KampfAktionen(mc, gegner, scanner);
    break;
    
                default:
                    System.err.println("Ungültige Eingabe!");
            }
        }
    }
}

