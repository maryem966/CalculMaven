package tn.enis.calcul;

public class MainCalcul {

    public static void main(String[] args) {
        CalculMetier cm = new CalculMetier();

        System.out.println("Somme : " + cm.somme(5, 10));
        System.out.println("Produit : " + cm.produit(5, 10));
    }
}
