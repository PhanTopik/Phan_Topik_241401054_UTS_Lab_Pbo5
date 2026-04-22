package jawaban3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LotreBoard board = new LotreBoard();
        board.generateBoard();

        System.out.println("Selamat Datang di Lotre Gosok!");

        while (true) {
            board.displayBoard();
            System.out.print("Masukkan Baris (0-3): "); int r = sc.nextInt();
            System.out.print("Masukkan Kolom (0-4): "); int c = sc.nextInt();

            if (!board.guess(r, c)) {
                board.displayBoard();
                System.out.println("ZONK! Kamu kena BOM. Anda kalah!.");
                break;
            }

            if (board.isGameOver()) {
                board.displayBoard();
                System.out.println("SELAMAT! kamu telah menang karena tidak membuka bom.");
                break;
            }
        }
    }
}