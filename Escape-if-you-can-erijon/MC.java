import java.util.*;

/**
 * MC - Hauptcharakter (Main Character)
 *
 * @author (Ihr Name)
 * @version (eine Versionsnummer oder ein Datum)
 */
public class MC
{
    protected String name;
    protected String geschlecht;
    protected int stufe;    // XP Level
    protected int xp;       // XP Punkte
    protected int sp;       // Skillpoints
    protected int lp;       // Lebenspunkte
    protected int angriff;
    protected int ausdauer;
    protected int muenzen;

    // Ausgerüstete Waffen
    protected Messer      ausgeruestetesMesser;
    protected Wurfmesser  ausgeruestesWurfmesser;

    private List<String> inventar = new ArrayList<>();

    public MC(String pName, String pGeschlecht)
    {
        name       = pName;
        geschlecht = pGeschlecht;
        stufe      = 0;
        xp         = 0;
        lp         = 100;
        angriff    = 1;
        ausdauer   = 100;
        muenzen    = 0;
    }

    // --- HEILEN ---
    public void heilen(int menge)
    {
        int maxLp = 100 + (stufe * 10);
        lp = Math.min(lp + menge, maxLp);
        System.out.println(name + " heilt sich um " + menge + " LP. Aktuelle LP: " + lp);
    }

    // --- XP & LEVEL UP ---
    public void xpErnten(int gewonneneXp)
    {
        xp += gewonneneXp;
        System.out.println("+" + gewonneneXp + " XP! Gesamt: " + xp);
        while (xp >= (stufe + 1) * 10)
        {
            xp -= (stufe + 1) * 10;
            stufenAufstieg();
        }
    }

    private void stufenAufstieg()
    {
        stufe++;
        sp++;
        angriff++;
        System.out.println("*** LEVEL UP! Du bist jetzt Stufe " + stufe + " ***");
        System.out.println("Angriff: " + angriff + " | SP: " + sp);
    }

    public boolean istTot()
    {
        return lp <= 0;
    }

    // --- WAFFEN AUSRÜSTEN ---
    public void ausruestenMesser(Messer m)
    {
        ausgeruestetesMesser = m;
        System.out.println(m.getName() + " ausgerüstet.");
    }

    public void ausruestenWurfmesser(Wurfmesser w)
    {
        ausgeruestesWurfmesser = w;
        System.out.println(w.getName() + " ausgerüstet.");
    }

    // --- INVENTAR ---
    public void zeigeInventar()
    {
        if (inventar.isEmpty())
            System.out.println("Dein Inventar ist leer.");
        else
            System.out.println("Inventar: " + String.join(", ", inventar));
    }

    public void addItem(String item)
    {
        inventar.add(item);
        System.out.println(item + " wurde eingesteckt.");
    }

    public List<String> getInventar() { return inventar; }

    // --- STATUS ANZEIGEN ---
    public void zeigeStatus()
    {
        System.out.println("=== " + name + " ===");
        System.out.println("Stufe:   " + stufe + " | XP: " + xp);
        System.out.println("LP:      " + lp);
        System.out.println("Angriff: " + angriff);
        System.out.println("Münzen:  " + muenzen);
        if (ausgeruestetesMesser != null)
            System.out.println("Messer:  " + ausgeruestetesMesser.getName() + " (Halt: " + ausgeruestetesMesser.getHaltbarkeit() + ")");
        if (ausgeruestesWurfmesser != null)
            System.out.println("Wurfm.:  " + ausgeruestesWurfmesser.getName() + " (" + ausgeruestesWurfmesser.getAnzahl() + " übrig)");
    }

    // --- GETTER & SETTER ---
    public String getName()             { return name; }
    public String getGeschlecht()       { return geschlecht; }
    public int    getStufe()            { return stufe; }
    public void   setStufe(int pStufe)  { stufe = pStufe; }
    public int    getXp()               { return xp; }
    public void   setXp(int pXp)        { xp = pXp; }
    public int    getLp()               { return lp; }
    public void   setLp(int pLp)        { lp = pLp; }
    public int    getAngriff()          { return angriff; }
    public void   setAngriff(int p)     { angriff = p; }
    public int    getAusdauer()         { return ausdauer; }
    public void   setAusdauer(int p)    { ausdauer = p; }
    public int    getSp()               { return sp; }
    public void   setSp(int pSp)        { sp = pSp; }
    public int    getMuenzen()          { return muenzen; }
    public void   setMuenzen(int p)     { muenzen = p; }
}
