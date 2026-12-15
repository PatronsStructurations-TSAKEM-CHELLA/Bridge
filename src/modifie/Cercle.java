package modifie;

public class Cercle extends Forme {
    public Cercle(Couleur color) {
        super(color);
    }

    @Override
    public void colorier() {
        System.out.print("Cercle rempli avec ");
        couleur.remplirCouleur();
    }
}