
/**
 * Beschreiben Sie hier die Klasse CodeSchluessel.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class CodeSchluessel implements Schluessel
{
    String name;
    String richtigerCode;
    int maxVersuche;
    int versuche;
    boolean istGesperrt;
    boolean istAktiv;

    
    public CodeSchluessel(String n, String code, int maxV)
    {
        name =n;
        richtigerCode = code;
        maxVersuche = maxV;
        versuche = 0;
        istGesperrt = false;
        istAktiv = false;
    }

    public void codeEingeben(String code) 
    { 
        if(istGesperrt) 
        { 
           System.out.println("Schlüssel ist gesperrt!");
           return;
        } 
        
        if(code.equals(richtigerCode)) 
        { 
            istAktiv =true; 
            System.out.println("Code korrekt! Schlüssel aktiviert.");
        } 
        else
        { 
            versuche++;
            System.out.println("Falscher Code!");
            if(versuche >= maxVersuche)
            { 
                istGesperrt = true;
                System.out.println("Zu viele Fehlversuche! Schlüssel gesperrt.");
            } 
        } 
    } 
    public boolean istBenutzbar()
    {
        return istAktiv && !istGesperrt;
    }

    public String getName()
    {
        return name;
    }

    public void benutzen()
    {
        System.out.println(name + " wurde benutzt.");
    }

    public void zeigeStatus()
    { 
        System.out.println("Versuche: " + versuche + "/" + maxVersuche);
    } 
}

