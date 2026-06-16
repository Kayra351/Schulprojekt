import java.util.*;

public class MC 
{
    protected String name;
    protected String geschlecht;
    protected int stufe; // XP Level
    protected int xp; // XP Point
    protected int sp; // <- Skillpoints
    protected int lp; // Lebenspunkte
    protected int angriff; 
    protected int ausdauer;
    protected int muenzen;
    
    private List<String> inventar = new ArrayList<>();

    public MC(String pName, String pGeschlecht)
    {
        name=pName;
        geschlecht=pGeschlecht;
        stufe=0;
        xp=0;
        lp=100;
        angriff=1;
        ausdauer=100;
        
    }

    public int getStufe()
    {
        return stufe;
    }

    public void setStufe(int pStufe)
    {
        stufe=pStufe;
    }

    public int getXp()
    {
        return xp;
    }

    public void setXp(int pXp)
    {
        xp=pXp;
    }

    public int getLp()
    {
        return lp;
    }

    public void setLp(int pLp)
    {
        lp=pLp;
    }

    public int getAngriff()
    {
        return angriff;
    }

    public void setAngriff(int pAngriff)
    {
        angriff=pAngriff;
    }

    public int getAusdauer()
    {
        return ausdauer;
    }

    public void setAusdauer(int pAusdauer)
    {
        ausdauer=pAusdauer;
    }

    public int getSp()
    {
        return sp;
    }

    public void setSp(int pSp)
    {
        sp=pSp;
    }

    public int getMuenzen()
    {
        return muenzen;
    }

    public void setMuenzen(int pMuenzen)
    {
        muenzen=pMuenzen;
    }
    
    // --- INVENTAR ---
    
    public void zeigeInventar() {
        if (inventar.isEmpty()) {
            System.out.println("Dein Inventar ist leer.");
        } else {
            System.out.println("Dein Inventar: " + String.join(", ", inventar));
        }
    }
    
    public void addItem(String item) {
        inventar.add(item);
        System.out.println(item + " wurde eingesteckt");
    }

    public List<String> getInventar() {
        return inventar;
    }
}

