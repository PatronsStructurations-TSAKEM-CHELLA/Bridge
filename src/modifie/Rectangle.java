package modifie;

public class Rectangle extends Forme {
    public Rectangle(Couleur color) {
        super(color);
    }

    @Override
    public void colorier() {
        System.out.print("Rectangle rempli avec ");
        couleur.remplirCouleur();
    }
}