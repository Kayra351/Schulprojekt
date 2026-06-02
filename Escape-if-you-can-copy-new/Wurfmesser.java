
/**
 * Beschreiben Sie hier die Klasse Wurfmesser.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Wurfmesser
{
    String name;
    int schaden;
    int anzahl;
    int trefferchance; // in Prozent
    int zufall;
   
    public Wurfmesser(String n, int s, int a, int t, int z)
    {
        name = n;
        schaden = s;
        anzahl = a;
        trefferchance = t;
        zufall  = z;
    }

    public void werfen() 
    { 
        if(anzahl > 0)
        { 
            anzahl--;
            if(treffer())
            { 
                System.out.println("Treffer! Schaden: " + schaden);
            } 
            else
            { 
               System.out.println("Verfehlt !");
            } 
        }
        
        else
        { 
            System.out.println("Keine Wurfmesser mehr!");
        } 
    } 
    
    public boolean treffer() 
    { 
        int zahl = zufall;
        return zahl < trefferchance;
    } 
    
    public boolean istLeer() 
    { 
        return anzahl <= 0;
    } 
    
    public void nachladen(int n)
    { 
        anzahl = anzahl + n;
        System.out.println(n + "Messer hinzufügen.");
    } 
    public void zeigeInfo() 
    { 
        System.out.println("Wurfmesser: " + name);
        System.out.println("Schaden: " + schaden);
        System.out.println("Anzahl: " + anzahl);
    } 
} 
    
