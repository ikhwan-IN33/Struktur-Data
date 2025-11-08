package Tugas_1;

import java.util.Arrays;
import java.util.LinkedList;

public class Tugas1 {
    public static void main(String[] agrs){

        int StrukturBaris;
        StrukturBaris = 0;
        System.out.println("StrukturBaris: " +StrukturBaris);

        String KataBaru = "Deklarasi tipe data String";
        System.out.println("KataBaru: " +KataBaru);

        int[] empatAngka = {7, 10, 20, 23};
        System.out.print("empat Angka: ");
        for (int num: empatAngka) {
            System.out.print(num+ " ");
        }
        System.out.println();

        String[][] Angka = {
            {"1", "3", "5"},
            {"14", "19", "20"},
            {"22", "27", "29"}
        };
        System.out.println("Angka (array 2D): ");
        for (int i=0; i<Angka.length; i++){
            for (int j=0; j<Angka.length; j++){
                System.out.print(Angka[i][j]+ " ");
            }
            System.out.println();
        }
        
        LinkedList<Integer> listAngka = new LinkedList<>(Arrays.asList(22,19,44,60,27));
        System.out.println("listAngka: " +listAngka);
    }
}
