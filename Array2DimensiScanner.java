package Array;

import java.util.Scanner;

public class Matriks2DimensiScanner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah baris matriks: ");
        int baris = input.nextInt();
        System.out.print("Masukkan jumlah kolom matriks: ");
        int kolom = input.nextInt();

        int[][] matriks = new int[baris][kolom];

        System.out.println("Masukkan angka matriks :");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Angka [" + i + "][" + j + "]: ");
                matriks[i][j] = input.nextInt();
            }
        }
        System.out.println("Hasil Matriks :");
        for (int i = 0; i < matriks.length; i++) {
            for (int j = 0; j < matriks[i].length; j++) {
                System.out.print(matriks[i][j] + " ");
            }
            System.out.println();
        }
    }
}
