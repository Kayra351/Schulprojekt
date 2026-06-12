/**
 * Beschreiben Sie hier die Klasse Shop.
 * @author xXLukasXx
 * @version ...
 */
import java.util.*;
import java.util.stream.Collectors;

public class Shop 
{
    // --- DEKLINATIONEN ---
    private int preis;
    private String Itemname;
    
    //static int muenzen = MC.muenzen;
    static List<Shop> itemsShop = new ArrayList<>(); //Arrayliste für die Items im Shop
    
    public Shop( String Itemname, int preis){
        this.Itemname= Itemname;
        this.preis= preis;
    }
    
    public static String readLineOrStop(Scanner scanner) {
        String input = scanner.nextLine();
        if(input.equalsIgnoreCase("stop")) {
            System.out.println("Spiel wurde gestoppt!");
            System.exit(0); // Programm sofort beenden
        }
        return input;
    }

    // --- PAUSE ---
    public static void pause(double sec) {
        try {
            Thread.sleep((long)(sec * 1000)); // <- Keine ms Angaben möglich!
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // --- SHOP START ---
    
    public static void shopstart(List<String> playerInv, MC mc) {
        boolean Shopantwort = false;

        // Shop *VARIABLEN NAME* = new Shop(*"ITEMNAME"*, *PREIS*);

        Shop eins = new Shop("Gegenstand1", 20);
        Shop zwei = new Shop("Gegenstand2", 21);
        Shop drei = new Shop("Gegenstand3", 22);
        Shop vier = new Shop("Gegenstand4", 23);
        Shop funf = new Shop("Gegenstand5", 24);

        // Liste aller Items im Shop
        List<Shop> itemsShop = new ArrayList<>(Arrays.asList(
            eins, zwei, drei, vier, funf 
        ));

        System.out.println("Willkommen im Shop");
        Scanner scanner = new Scanner(System.in); 
        while(!Shopantwort){
            System.out.println("Deine Münzen: " + mc.getMuenzen());
            System.out.println("Was möchtest du kaufen?");
            System.out.println("Items: " + itemsShop.stream() // Anzeige aller Items
            .map(s -> s.getItemname() + " (" + s.getPreis() + ")")
            .collect(Collectors.joining(", ")));
            String antwort = scanner.nextLine();  
                
            // Checken was eingegebn wurde
            if(antwort.equalsIgnoreCase("Gegenstand1")|antwort.equalsIgnoreCase("Gegenstand2")|antwort.equalsIgnoreCase("Gegenstand3")|antwort.equalsIgnoreCase("Gegenstand4")|antwort.equalsIgnoreCase("Gegenstand5"))
            {  
                if(antwort.equalsIgnoreCase("Gegenstand1")) {
                    Kaufen(eins. getItemname(), eins.getPreis(), mc); // Name + Preis
                } else if(antwort.equalsIgnoreCase("Gegenstand2")) {
                    Kaufen(zwei. getItemname(), zwei.getPreis(), mc); // Name + Preis
                } else if(antwort.equalsIgnoreCase("Gegenstand3")) {
                    Kaufen(drei. getItemname(), drei.getPreis(), mc); // Name + Preis
                } else if(antwort.equalsIgnoreCase("Gegenstand4")) {
                    Kaufen(vier. getItemname(), vier.getPreis(), mc); // Name + Preis
                } else if(antwort.equalsIgnoreCase("Gegenstand5")) {
                    Kaufen(funf. getItemname(), funf.getPreis(), mc); // Name + Preis
                }
                System.out.println("Du hast noch " + mc.muenzen + " Münzen übrig");
                Shopantwort = true;
                    
            } else {
                    System.out.print('\u000c');
                    System.err.println("Das Item gibt es zurzeit nicht"); // Error (Falsche Eingabe)
                    System.out.println("Such dir was anderes aus");
            }
            if(antwort.equalsIgnoreCase("Gegenstand1"))
            {
                Shopantwort = true;
            }
            else if(antwort.equalsIgnoreCase("Gegenstand2"))
            {
                Shopantwort = true;    
            }
            else if(antwort.equalsIgnoreCase("Gegenstand3"))
            {
                Shopantwort = true;   
            }
            else if(antwort.equalsIgnoreCase("Gegenstand4"))
            {
                Shopantwort = true;                    
            }
            else if(antwort.equalsIgnoreCase("Gegenstand5"))
            {
                Shopantwort = true;                   
            }
        }
    }

    // --- KAUFEN ---

    public static void Kaufen(String itemName, int pPreis, MC mc)
    {
        if(mc.muenzen >= pPreis)
        {
            System.out.print('\u000c');
            Ort.playerInv.add(itemName);
            itemsShop.removeIf(s -> s.getItemname().equalsIgnoreCase(itemName));
            mc.muenzen = mc.muenzen - pPreis;
            System.out.println("Item wurde gekauft"); // Success
            pause(1);
        }
        else
        {
            System.out.print('\u000c');
            System.err.println("Du hast nicht genug Münzen dafür"); // Error (Zu wenig Münzen)
            pause(1);
        }
    }

    // --- GETTER & SETTER ---

    public int getMuenzen(MC mc) 
    {
       return mc.muenzen;
    }
    
    public int getPreis()  
    {
       return preis;
    }

    public String getItemname()
    {
        return Itemname;
    }
        
    public void setMuenzen(int muenzen, MC mc) 
    {
        mc.muenzen = muenzen;
    }
        
    public void setPreis(int preis) 
    {
       this.preis = preis;
    }
        
    public void setItemname(String Itemname)
    {
        this.Itemname= Itemname;
    }
}

