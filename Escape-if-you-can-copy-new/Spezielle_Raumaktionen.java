
/**
 * Beschreiben Sie hier die Klasse Spezielle_Raumaktionen.
 * -Shop,Rätsel,Monster,/Gegner/Fallen
 * @author () 
 * @version (27.03.2026)
 */
public class Spezielle_Raumaktionen
{
    
   private String Shop;
   private String Rätsel;
   private String Monster;
   private String Gegner;
   private String Fallen;
   
   public Spezielle_Raumaktionen(String shop,String Rätsel,String Monster,String Fallen)
   {
this.Shop = Shop;
this.Rätsel = Rätsel;
this.Monster = Monster;
this.Gegner = Gegner;
this.Fallen = Fallen;
}
public String getShop()
{ 
    return Shop;
}
public String getRätsel()
{ 
    return Rätsel;
}
public String getMonster()
{
     return Monster;
}
public String getGegner()
{
    return Gegner;
}
public String getFallen()
{
    return Fallen;
}
public void Raumaktionen(Ort Raum)
{
int zufallszahl = (int)(Math.random() * 6) + 1;
    switch (zufallszahl) {
    case 1:
        Raum.setSpecial("shop");
        System.out.println("Shop");
        break;
    case 2:
        Raum.setSpecial("Rätsel");
        System.out.println("Rätsel");
        break;
    case 3:
        Raum.setSpecial("Monster");
        System.out.println("Monster");
        break;
    case 4:
        Raum.setSpecial("Gegner");
        System.out.println("Gegner");
        break;
    case 5:
        Raum.setSpecial("Fallen");
        System.out.println("Fallen");
        break;
    default:
        Raum.setSpecial("Unbekannter Raum");
        System.out.println("Unbekannter Raum");
        break;
}
}
}

