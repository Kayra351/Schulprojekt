/**
 * Beschreiben Sie hier die Klasse Falle.
 * @author (Ihr Name) 
 * @version (eine Versionsnummer oder ein Datum)
 */

import java.util.Random;

public class Türfalle
{
    private int fallentür;
    private Random zufall;

    public Türfalle()
    {
        zufall = new Random();
        fallentür = zufall.nextInt(3) + 1;  
    }


    public int getFallentür()
    {
        return fallentür;
}

  
 public void öffneTür(int türnummer)
{
    if (türnummer == fallentür)
    {
        switch (fallentür)
        {
            case 1:
                System.out.println("Die Tür geht hinter dir zu");
                break;
            case 2:
                System.out.println("Ein Monster erscheint aus der Dunkelheit und verfolgt den Spieler");
                break;
            case 3:
                System.out.println("Eine Falltür öffnet sich unter dem Spieler und er fällt eine Etage hinunter");
                break;
            case 4:
                System.out.println("der Spielere öffnet die Falsche Tür und verliert alle Items");
                break;
            case 5:
                System.out.println("der Spieler wird vergiftet");
                break;
            case 6:
                System.out.println("Tür verschluckt den Spieler und spuckt ihn woanders aus");
                break;
            case 7:
                System.out.println("Spieler verliert Leben");
                break;
            case 8: 
                System.out.println("Falltür schließt sich wieder Spieler kann sich retten, wenn er schnell reagiert");
                break; 
        
                
        
        }
    }
    else
    {
        System.out.println("Nichts passiert.");
    }
}
}
