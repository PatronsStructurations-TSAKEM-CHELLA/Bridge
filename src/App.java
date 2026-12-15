public class App {
    public static void main(String[] args) {
        // 1. EXEMPLE DU COURS : Rectangle & Cercle / Rouge & Bleu
        System.out.println("=== EXEMPLE DU COURS (Bridge) ===");
        cours.Forme s1 = new cours.Rectangle(new cours.CouleurRouge());
        s1.colorier();

        cours.Forme c1 = new cours.Cercle(new cours.CouleurRouge());
        c1.colorier();

        cours.Forme s2 = new cours.Rectangle(new cours.CouleurBleu());
        s2.colorier();

        cours.Forme c2 = new cours.Cercle(new cours.CouleurBleu());
        c2.colorier();

        // 2. EXERCICE / MODIFIE : Ajout de Triangle et CouleurVert
        System.out.println("\n=== EXERCICE / MODIFIE (Ajout Triangle & CouleurVert) ===");
        modifie.Forme t1 = new modifie.Triangle(new modifie.CouleurVert());
        t1.colorier();

        modifie.Forme t2 = new modifie.Triangle(new modifie.CouleurRouge());
        t2.colorier();

        modifie.Forme c3 = new modifie.Cercle(new modifie.CouleurVert());
        c3.colorier();
    }
}