package modifie;

public class Triangle extends Forme {
    public Triangle(Couleur color) {
        super(color);
    }

    @Override
    public void colorier() {
        System.out.print("Triangle rempli avec ");
        couleur.remplirCouleur();
    }
}