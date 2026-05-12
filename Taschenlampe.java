
/**
 * Beschreiben Sie hier die Klasse Taschenlampe.
 * 
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */
public class Taschenlampe
{
    String name;
    boolean istAn;
    int batterie;

   
    public Taschenlampe(String n, int b)
    {
        name = n;
        batterie = b;
        istAn = false;
        
    }

    public void eischalten()
    { 
        if(batterie > 0)
        { 
            istAn = true;
            System.out.println("Taschenlampe ist an.");
        } 
        else
        { 
            System.out.println("Batterie leer!");
        } 
    } 
    
    public void ausschalten()
    { 
        istAn = false;
        System.out.println("Taschenlampe ist aus.");
    } 
    
    public void leuchten()
    { 
        if(istAn && batterie > 0)
        { 
            batterie--;
            System.out.println("Leuchtet ...Batterie: " + batterie);
        } 
    } 
    
    public boolean istLeer()
    { 
        return batterie <= 0;
    } 
    
    public void aufladen()
    { 
        batterie = 100;
        System.out.println("Batterie voll geladen.");
    } 
} 