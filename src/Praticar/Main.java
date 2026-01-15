package Praticar;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        double[] notasAlunos = new double[4];
        notasAlunos[0] = 8.8;
        notasAlunos[1] = 5.8;
        notasAlunos[2] = 9.8;
        notasAlunos[3] = 7.4;


        System.out.println(Arrays.toString(notasAlunos));
        double total = 0;
        for (int i = 0; i < notasAlunos.length; i++) {
            total += notasAlunos[i];
        }

        System.out.println("Total: " + total/ notasAlunos.length);
    }
}
