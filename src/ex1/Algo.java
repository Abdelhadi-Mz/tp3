package ex1;

import java.util.Scanner;

public class Algo {
    private int limit;

    public Algo (int limit) {
        this.limit = limit;
    }

    public double compute() {
        double total = 0.0;
        for (int i = 1; i <= limit; i++) {
            total += 1.0 / i;
        }
        return total;
    }

    public void display() {
        System.out.printf("H_%d = %.6f%n", limit, compute());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int value = input.nextInt();

        if (value <= 0) {
            System.out.println("The number must be positive.");
        } else {
            Algo series = new Algo(value);
            series.display();
        }

        input.close();
    }
}

