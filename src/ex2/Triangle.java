package ex2;

import java.util.Scanner;

public class Triangle {
    private int height;

    public Triangle(int height) {
        this.height = height;
    }

    public void draw() {
        for (int i = 1; i <= height; i++) {
            int stars = 2 * i - 1;
            for (int j = 1; j <= stars; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Entrez la hauteur du triangle : ");
        int h = input.nextInt();

        if (h <= 0) {
            System.out.println("La hauteur doit être positive.");
        } else {
            Triangle t = new Triangle(h);
            t.draw();
        }

        input.close();
    }
}
