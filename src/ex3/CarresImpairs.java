package ex3;

import java.util.Scanner;

public class CarresImpairs {
    private int nombre;

    public CarresImpairs(int nombre) {
        this.nombre = nombre;
    }

    public void afficher() {
        int[] tableau = new int[nombre];
        int impair = 1;
        for (int i = 0; i < nombre; i++) {
            tableau[i] = impair * impair;
            impair += 2;
        }
        impair = 1;
        for (int i = 0; i < nombre; i++) {
            System.out.println(impair + " a pour carre " + tableau[i]);
            impair += 2;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Combien de valeurs : ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Le nombre doit être positif.");
        } else {
            CarresImpairs obj = new CarresImpairs(n);
            obj.afficher();
        }

        input.close();
    }
}

