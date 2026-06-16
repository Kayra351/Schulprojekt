
/**
 * Beschreiben Sie hier die Klasse ReatselSchluessel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class ReatselSchluessel implements Schluessel
{
    String name;
    String raetselFrage;
    String raetselAntwort;
    boolean istGeloest;

    
    public ReatselSchluessel(String n, String frage, String antwort)
    {
        name = n;
        raetselFrage = frage;
        raetselAntwort = antwort;
        istGeloest = false;
    }

    public void zeigeFrage()
    { 
        System.out.println(raetselFrage);
    } 
    
    public void pruefeAntwort(String antwort)
    { 
        if(antwort.equals(raetselAntwort))
        { 
            istGeloest = true;
            System.out.println("Richtig! Der Schlüssel ist aktviert:");
        } 
        else
        { 
            System.out.println("Falsch! Versuche es nochmal.");
        } 
    } 
    
    public boolean istBenutzbar()
    {
        return istGeloest;
    }

    public String getName()
    {
        return name;
    }

    public void benutzen()
    {
        System.out.println(name + " wurde benutzt.");
    }

    public void loese(java.util.Scanner scanner)
    {
        zeigeFrage();
        while (!istGeloest) {
            System.out.print("Antwort: ");
            String antwort = scanner.nextLine();
            pruefeAntwort(antwort);
        }
    }

    public void zeigeInfo()
    { 
        System.out.println("Rätsel-Schlüssel: " + name);
    } 
} 
