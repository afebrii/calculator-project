import java.util.InputMismatchException;
import java.util.Scanner;

public class Calculator {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Error: Pembagian dengan nol tidak diperbolehkan.");
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("=========================================");
        System.out.println("      PROGRAM KALKULATOR SEDERHANA       ");
        System.out.println("=========================================");

        while (isRunning) {
            System.out.println("\nPilih Operasi:");
            System.out.println("1. Penjumlahan (+)");
            System.out.println("2. Pengurangan (-)");
            System.out.println("3. Perkalian   (*)");
            System.out.println("4. Pembagian   (/)");
            System.out.println("0. Keluar");
            System.out.print("Masukkan pilihan (0-4): ");

            try {
                int choice = scanner.nextInt();

                if (choice == 0) {
                    System.out.println("Terima kasih telah menggunakan kalkulator.");
                    isRunning = false;
                    continue;
                }

                if (choice < 1 || choice > 4) {
                    System.out.println("Pilihan tidak valid. Silakan pilih angka 0 sampai 4.");
                    continue;
                }

                System.out.print("Masukkan angka pertama: ");
                double num1 = scanner.nextDouble();

                System.out.print("Masukkan angka kedua  : ");
                double num2 = scanner.nextDouble();

                double result;
                switch (choice) {
                    case 1:
                        result = add(num1, num2);
                        System.out.printf("Hasil: %.2f + %.2f = %.2f%n", num1, num2, result);
                        break;
                    case 2:
                        result = subtract(num1, num2);
                        System.out.printf("Hasil: %.2f - %.2f = %.2f%n", num1, num2, result);
                        break;
                    case 3:
                        result = multiply(num1, num2);
                        System.out.printf("Hasil: %.2f * %.2f = %.2f%n", num1, num2, result);
                        break;
                    case 4:
                        result = divide(num1, num2);
                        System.out.printf("Hasil: %.2f / %.2f = %.2f%n", num1, num2, result);
                        break;
                }
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan angka.");
                scanner.nextLine(); // Membersihkan buffer scanner
            }
        }

        scanner.close();
    }
}