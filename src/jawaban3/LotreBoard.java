package jawaban3;

import java.util.Random;

public class LotreBoard {
    int[][] data = new int[4][5];
    boolean[][] revealed = new boolean[4][5];
    int kotakTerbuka = 0;

    public void generateBoard() {
        Random rand = new Random();
        int count = 0;
        while (count < 2) {
            int r = rand.nextInt(4);
            int c = rand.nextInt(5);
            if (data[r][c] == 0) {
                data[r][c] = 1;
                count++;
            }
        }
    }

    public void displayBoard() {
        System.out.println("\n  0 1 2 3 4 (Kolom)");
        for (int i = 0; i < 4; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < 5; j++) {
                if (!revealed[i][j]) System.out.print("* ");
                else System.out.print(data[i][j] == 1 ? "X " : "O ");
            }
            System.out.println();
        }
    }

    public boolean guess(int r, int c) {
        if (revealed[r][c]) return true;
        revealed[r][c] = true;
        if (data[r][c] == 1) return false;
        kotakTerbuka++;
        return true;
    }

    public boolean isGameOver() {
        return kotakTerbuka == 18;
    }
}