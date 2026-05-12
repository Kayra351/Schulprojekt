import java.util.*;

public class Main {
    public static void main(String[] args, MC mc)  {
        boolean JNb = false;
        
        System.out.println("Willkommen zu 'Escape If You Can'");
        Ort.pause(2);
        
        System.out.println("Das Spiel ist komplett Textbasierend und es wird keine Bilder enthalten!");
        Ort.pause(3);
        
        //Ort *NAME* = new Ort("*NAME*" , "*ETAGE / ORT*", "LORE (KURZE GESCHICHTE)");
                
        Ort kellershop = new Ort("Shop Keller", "KG", "Dies ist ein Obdachloser");
        Ort egshop = new Ort("Shop EG", "EG", "Dies ist ein Obdachloser");
        Ort ogshop = new Ort("Shop OG", "1. OG", "Dies ist ein Obdachloser");
        Ort dbshop = new Ort("Shop DB", "Dachboden", "Dies ist ein Obdachloser");
        Ort wohnzimmer = new Ort("Wohnzimmer", "EG", "Hier lebt der Bruder vom Obdachlosen... bzw. lebte");
        Ort esszimmer = new Ort("Esszimmer", "EG", "Hier wurden Ratten gegessen");
        Ort badezimmer = new Ort("Badezimmer", "EG", "Hier ist überall Fußpilz auf dem Boden, trage Schlappen");
        Ort kuche = new Ort("Küche", "EG", "Hier wurde die Mutter beim Frühstück ermordet");
        Ort schlafzimmer = new Ort("Schlafzimmer", "1. OG", "Hier sind viele Dinge passiert...");
        Ort kinderzimmer = new Ort("Kinderzimmer", "1. OG", "Ein kleiner Junge ist nie mehr aufgewacht");
        Ort bibliothek = new Ort("Bibliothek", "Dachboden", "Viele Bücher");
        Ort kellerflur = new Ort("Kellerflur", "KG", "Hier stinkt es");
        Ort egflur = new Ort("EG Flur", "EG", "Da liegt ein Mann");
        Ort ogflur = new Ort("OG Flur", "1. OG", "Da liegt eine Frau");
        Ort dbflur = new Ort("Dachboden Flur", "Dachboden", "Sehr eng und Tiefe Decke... Kopf einziehen");
        Ort treppe = new Ort ("Treppen", "Haus", "Da ist ein Betrunkener Mann");
        
        egflur.setHatShop(true);
        ogflur.setHatShop(true);
        dbflur.setHatShop(true);
        kellerflur.setHatShop(true);
        
        //--- RAUM NACHBARN ---
        //KELLER
        kellerflur.verbinde(kellershop);
        
        //EG
        egflur.verbinde(egshop);
        egflur.verbinde(wohnzimmer);
        egflur.verbinde(kuche);
        egflur.verbinde(badezimmer);
        egflur.verbinde(esszimmer);
        kuche.verbinde(esszimmer);
        
        //OG
        ogflur.verbinde(ogshop);
        ogflur.verbinde(schlafzimmer);
        ogflur.verbinde(kinderzimmer);
        
        //DB
        dbflur.verbinde(bibliothek);
        dbflur.verbinde(dbshop);
        
        //TREPPEN
        treppe.verbinde(egflur);
        treppe.verbinde(ogflur);
        treppe.verbinde(dbflur);
        treppe.verbinde(kellerflur);
        
        //--- RAUM ITEMS---
        kuche.itemAdd("Rostiges Messer");
        kuche.itemAdd("Zerbrochene Flasche");

        kinderzimmer.itemAdd("Teddybär");
        kinderzimmer.itemAdd("Blutiges Spielzeug");
        kinderzimmer.itemAdd("Zerrissenes Kinderbuch");

        schlafzimmer.itemAdd("Tagebuch");
        schlafzimmer.itemAdd("Verstaubtes Foto");
        schlafzimmer.itemAdd("Medikamente");

        bibliothek.itemAdd("Altes Buch");
        bibliothek.itemAdd("Schlüssel");
        bibliothek.itemAdd("Geheime Notizen");

        badezimmer.itemAdd("Benutzte Bandage");
        badezimmer.itemAdd("Spiegelteil (Scherbe)");

        wohnzimmer.itemAdd("Fernbedienung");
        wohnzimmer.itemAdd("Familienfoto");

        kellerflur.itemAdd("Tote Ratte");
        kellerflur.itemAdd("Taschenlampe");
        kellerflur.itemAdd("Rostiger Schlüssel");
        
        List<Ort> orte = Arrays.asList(
            kellershop, egshop, ogshop, dbshop,
            wohnzimmer, esszimmer, badezimmer, kuche,
            egflur, schlafzimmer, kinderzimmer, kellerflur,
            ogflur, dbflur, bibliothek, treppe
        );
        
        Ort aktuellerOrt = orte.get(8);
        
        Scanner scanner = new Scanner(System.in);
        while(!JNb) {
            Ort.creepyText("Bist du bereit? (J/N)");
            Ort.pause(2.1);
            String JN = Ort.readLineOrStop(scanner).toLowerCase();
            if(JN.equalsIgnoreCase("J")) {
                JNb = true;
                System.out.println("Dann los gehts");
                Ort.ls();
                Ort.pause(1.5);
                Ort.aktionen(aktuellerOrt, scanner, orte, mc);               
            } else if(JN.equalsIgnoreCase("N")) {
                JNb = true;
                System.out.println("Dann Pech");
                System.exit(0);
            } else if(JN.equalsIgnoreCase("Skip")){
                JNb = true;
                System.out.println("Dann starten wir! (Ohne Ladebildschirm)");
                Ort.pause(1.5);
                Ort.aktionen(aktuellerOrt, scanner, orte, mc);
            } else {
                System.err.println("Ungültige Eingabe!");
                Ort.cs();
            }
        }
        
        aktuellerOrt = Ort.bewege(aktuellerOrt, scanner, orte);
        Ort.aktionen(aktuellerOrt, scanner, orte, mc);
    }
}
