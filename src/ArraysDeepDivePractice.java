import java.util.Arrays;
import java.util.Random;

public class ArraysDeepDivePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Arrays Deep Dive
         *
         * Tujuan: Menguasai array multidimensi, jagged array,
         * operasi lanjutan, parameter/return, dan utility methods.
         */

        // ===== ARRAY MULTIDIMENSI DASAR =====
        System.out.println("=== ARRAY MULTIDIMENSI DASAR ===");

        // Latihan 1: Membuat dan mengisi array 2D (matriks)
        int[][] matrix = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        System.out.println("Matriks 3x4:");
        displayMatrix(matrix);

        // Latihan 2: Array 2D dengan inisialisasi langsung
        String[][] board = {
                {".", ".", "."},
                {".", ".", "."},
                {".", ".", "."}
        };

        board[0][0] = "X";
        board[1][1] = "X";
        board[2][2] = "X";

        board[0][2] = "O";
        board[1][0] = "O";
        board[2][1] = "O";

        System.out.println("\nPapan Tic-Tac-Toe:");
        for (String[] row : board) {
            for (String cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }

        // ===== ARRAY JAGGED (IRREGULAR) =====
        System.out.println("\n=== ARRAY JAGGED (IRREGULAR) ===");
        int[][] jagged = new int[4][];
        jagged[0] = new int[2];
        jagged[1] = new int[4];
        jagged[2] = new int[3];
        jagged[3] = new int[5];

        int value = 1;
        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                jagged[i][j] = value++;
            }
        }

        for (int i = 0; i < jagged.length; i++) {
            System.out.println("Baris " + i + " (" + jagged[i].length + " kolom): " + Arrays.toString(jagged[i]));
        }

        // ===== OPERASI LANJUTAN PADA ARRAY =====
        System.out.println("\n=== OPERASI LANJUTAN PADA ARRAY ===");
        int[][] matA = {{1, 2, 3}, {4, 5, 6}};
        int[][] matB = {{6, 5, 4}, {3, 2, 1}};

        int[][] hasilTambah = addMatrices(matA, matB);
        int[][] hasilKali = multiplyByScalar(matA, 2);

        System.out.println("Penjumlahan Matriks:");
        displayMatrix(hasilTambah);

        System.out.println("Perkalian Matriks dengan Skalar 2:");
        displayMatrix(hasilKali);

        // ===== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE =====
        System.out.println("\n=== ARRAY SEBAGAI PARAMETER DAN RETURN VALUE ===");
        int[] numbers = {64, 34, 25, 12, 22, 11, 90};

        System.out.println("Array awal: " + Arrays.toString(numbers));

        int[] sorted = sortArray(numbers);
        System.out.println("Array terurut: " + Arrays.toString(sorted));

        int[] reversed = reverseArray(sorted);
        System.out.println("Array dibalik: " + Arrays.toString(reversed));

        int[] minMax = findMinMax(numbers);
        System.out.println("Nilai Minimum = " + minMax[0] + ", Maksimum = " + minMax[1]);

        // ===== UTILITY METHODS JAVA.UTIL.ARRAYS =====
        System.out.println("\n=== UTILITY METHODS JAVA.UTIL.ARRAYS ===");
        int[] data = {5, 2, 8, 1, 9, 3};
        System.out.println("Data awal: " + Arrays.toString(data));

        Arrays.sort(data);
        System.out.println("Setelah sort: " + Arrays.toString(data));

        int cari = 8;
        int posisi = Arrays.binarySearch(data, cari);
        System.out.println("Posisi elemen " + cari + " = " + posisi);

        int[] filled = new int[5];
        Arrays.fill(filled, 7);
        System.out.println("Array diisi dengan 7: " + Arrays.toString(filled));

        int[] copy = Arrays.copyOf(data, 10);
        System.out.println("Copy array (ukuran 10): " + Arrays.toString(copy));

        int[] data2 = {1, 2, 3, 5, 8, 9};
        System.out.println("Apakah data sama dengan data2? " + Arrays.equals(data, data2));

        // ===== ARRAY 3D DAN KOMPLEKS =====
        System.out.println("\n=== ARRAY 3D DAN KOMPLEKS ===");
        int[][][] array3D = new int[2][3][4];
        int num = 1;

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 3; j++) {
                for (int k = 0; k < 4; k++) {
                    array3D[i][j][k] = num++;
                }
            }
        }

        for (int i = 0; i < 2; i++) {
            System.out.println("Matriks ke-" + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                System.out.println(Arrays.toString(array3D[i][j]));
            }
            System.out.println();
        }

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");
        String[] namaMahasiswa = {"Alice", "Bob", "Charlie", "Diana", "Eva"};
        String[] mataKuliah = {"Math", "Physics", "Chemistry", "Biology"};

        int[][] nilai = new int[namaMahasiswa.length][mataKuliah.length];
        fillRandomGrades(nilai, 60, 100);

        System.out.println("Nilai Mahasiswa:");
        System.out.printf("%-10s", "Nama");
        for (String mk : mataKuliah) {
            System.out.printf("%-12s", mk);
        }
        System.out.println("Rata-rata");

        double[] rataMahasiswa = new double[namaMahasiswa.length];
        for (int i = 0; i < nilai.length; i++) {
            System.out.printf("%-10s", namaMahasiswa[i]);
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.printf("%-12d", nilai[i][j]);
            }
            rataMahasiswa[i] = calculateAverage(nilai[i]);
            System.out.printf("%.2f\n", rataMahasiswa[i]);
        }

        System.out.println("\nRata-rata per mata kuliah:");
        for (int j = 0; j < mataKuliah.length; j++) {
            int[] kolom = new int[nilai.length];
            for (int i = 0; i < nilai.length; i++) {
                kolom[i] = nilai[i][j];
            }
            double rataMK = calculateAverage(kolom);
            System.out.printf("%-12s: %.2f\n", mataKuliah[j], rataMK);
        }

        int indexTop = 0;
        for (int i = 1; i < rataMahasiswa.length; i++) {
            if (rataMahasiswa[i] > rataMahasiswa[indexTop]) {
                indexTop = i;
            }
        }
        System.out.println("\nMahasiswa dengan nilai tertinggi: " + namaMahasiswa[indexTop] +
                " (Rata-rata: " + rataMahasiswa[indexTop] + ")");
    }

    // ===== IMPLEMENTASI METHODS =====

    public static int[][] addMatrices(int[][] matrix1, int[][] matrix2) {
        int[][] result = new int[matrix1.length][matrix1[0].length];
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j < matrix1[i].length; j++) {
                result[i][j] = matrix1[i][j] + matrix2[i][j];
            }
        }
        return result;
    }

    public static int[][] multiplyByScalar(int[][] matrix, int scalar) {
        int[][] result = new int[matrix.length][matrix[0].length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                result[i][j] = matrix[i][j] * scalar;
            }
        }
        return result;
    }

    public static int[] sortArray(int[] arr) {
        int[] copy = Arrays.copyOf(arr, arr.length);
        Arrays.sort(copy);
        return copy;
    }

    public static int[] reverseArray(int[] arr) {
        int[] result = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            result[i] = arr[arr.length - 1 - i];
        }
        return result;
    }

    public static int[] findMinMax(int[] arr) {
        int min = arr[0];
        int max = arr[0];
        for (int n : arr) {
            if (n < min) min = n;
            if (n > max) max = n;
        }
        return new int[]{min, max};
    }

    public static void displayMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static void fillRandomGrades(int[][] grades, int min, int max) {
        Random rand = new Random();
        for (int i = 0; i < grades.length; i++) {
            for (int j = 0; j < grades[i].length; j++) {
                grades[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    public static double calculateAverage(int[] values) {
        double sum = 0;
        for (int v : values) sum += v;
        return sum / values.length;
    }
}
