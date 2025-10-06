import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class CollectionsPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Collections
         *
         * Tujuan: Menguasai ArrayList, generics, operasi CRUD, iterasi,
         * utility Collections, dan penerapan nyata.
         */

        // ===== PERBEDAAN ARRAY VS ARRAYLIST =====
        System.out.println("=== PERBEDAAN ARRAY VS ARRAYLIST ===");

        // Array: ukuran tetap
        int[] arrayInt = new int[3];
        arrayInt[0] = 10;
        arrayInt[1] = 20;
        arrayInt[2] = 30;
        // arrayInt[3] = 40; // ❌ Error: IndexOutOfBounds

        // ArrayList: dinamis
        ArrayList<Integer> listInt = new ArrayList<>();
        for (int i = 1; i <= 5; i++) {
            listInt.add(i * 10);
        }

        System.out.println("Array panjang tetap: " + arrayInt.length);
        System.out.println("ArrayList ukuran dinamis: " + listInt.size());
        System.out.println("Isi ArrayList: " + listInt);
        // Perbedaan: array ukuran tetap, ArrayList bisa bertambah tanpa batas

        // ===== GENERICS DASAR =====
        System.out.println("\n=== GENERICS DASAR ===");

        ArrayList rawList = new ArrayList(); // tanpa generics (tidak type-safe)
        rawList.add("Teks");
        rawList.add(123);
        rawList.add(45.6);
        System.out.println("Raw List: " + rawList);

        ArrayList<String> listString = new ArrayList<>();
        listString.add("Satu");
        listString.add("Dua");
        listString.add("Tiga");
        System.out.println("ArrayList<String>: " + listString);

        ArrayList<Double> listDouble = new ArrayList<>();
        listDouble.add(3.14);
        listDouble.add(2.71);
        System.out.println("ArrayList<Double>: " + listDouble);

        // ===== OPERASI CRUD PADA ARRAYLIST =====
        System.out.println("\n=== OPERASI CRUD PADA ARRAYLIST ===");

        ArrayList<String> daftarMahasiswa = new ArrayList<>();
        daftarMahasiswa.add("Alice");
        daftarMahasiswa.add("Bob");
        daftarMahasiswa.add("Charlie");
        daftarMahasiswa.add("Diana");
        daftarMahasiswa.add("Eva");
        daftarMahasiswa.add(2, "Frank"); // tambah di posisi 2
        System.out.println("Daftar mahasiswa: " + daftarMahasiswa);

        // Read
        System.out.println("Mahasiswa pertama: " + daftarMahasiswa.get(0));
        System.out.println("Mahasiswa terakhir: " + daftarMahasiswa.get(daftarMahasiswa.size() - 1));
        System.out.println("Apakah mengandung 'Diana'? " + daftarMahasiswa.contains("Diana"));
        System.out.println("Index 'Bob': " + daftarMahasiswa.indexOf("Bob"));
        System.out.println("Ukuran daftar: " + daftarMahasiswa.size());

        // Update
        daftarMahasiswa.set(1, "Bobby");
        System.out.println("Setelah update: " + daftarMahasiswa);

        // Delete
        daftarMahasiswa.remove(3);
        daftarMahasiswa.remove("Eva");
        System.out.println("Setelah hapus: " + daftarMahasiswa);
        daftarMahasiswa.clear();
        System.out.println("Setelah clear, kosong? " + daftarMahasiswa.isEmpty());

        // ===== ITERASI ARRAYLIST =====
        System.out.println("\n=== ITERASI ARRAYLIST ===");
        ArrayList<Integer> angka = new ArrayList<>();
        Collections.addAll(angka, 10, 20, 30, 40, 50);

        System.out.println("For loop biasa:");
        for (int i = 0; i < angka.size(); i++) System.out.print(angka.get(i) + " ");
        System.out.println();

        System.out.println("Enhanced for loop:");
        for (int n : angka) System.out.print(n + " ");
        System.out.println();

        System.out.println("While loop:");
        int i = 0;
        while (i < angka.size()) {
            System.out.print(angka.get(i) + " ");
            i++;
        }
        System.out.println();

        System.out.println("Iterator:");
        Iterator<Integer> it = angka.iterator();
        while (it.hasNext()) System.out.print(it.next() + " ");
        System.out.println();

        // ===== ARRAYLIST DENGAN TIPE DATA KOMPLEKS =====
        System.out.println("\n=== ARRAYLIST DENGAN TIPE DATA KOMPLEKS ===");
        ArrayList<String[]> dataMahasiswa = new ArrayList<>();
        dataMahasiswa.add(new String[]{"Alice", "001", "Informatika"});
        dataMahasiswa.add(new String[]{"Bob", "002", "Sistem Informasi"});
        dataMahasiswa.add(new String[]{"Charlie", "003", "Teknik Komputer"});

        System.out.printf("%-10s %-10s %-20s\n", "Nama", "NIM", "Jurusan");
        for (String[] mhs : dataMahasiswa) {
            System.out.printf("%-10s %-10s %-20s\n", mhs[0], mhs[1], mhs[2]);
        }

        // ===== UTILITY METHODS COLLECTIONS =====
        System.out.println("\n=== UTILITY METHODS COLLECTIONS ===");
        ArrayList<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 64, 34, 25, 12, 22, 11, 90);
        System.out.println("Awal: " + numbers);

        Collections.sort(numbers);
        System.out.println("Sort: " + numbers);

        Collections.reverse(numbers);
        System.out.println("Reverse: " + numbers);

        Collections.shuffle(numbers);
        System.out.println("Shuffle: " + numbers);

        System.out.println("Max: " + Collections.max(numbers));
        System.out.println("Min: " + Collections.min(numbers));
        System.out.println("Frekuensi 22: " + Collections.frequency(numbers, 22));

        // ===== SEARCHING DAN SORTING =====
        System.out.println("\n=== SEARCHING DAN SORTING ===");
        ArrayList<String> buah = new ArrayList<>();
        Collections.addAll(buah, "Apel", "Jeruk", "Mangga", "Pisang", "Anggur");

        Collections.sort(buah);
        System.out.println("Buah diurutkan: " + buah);

        int idx = Collections.binarySearch(buah, "Mangga");
        System.out.println("Binary Search 'Mangga': index " + idx);

        int idxLinear = linearSearch(buah, "Pisang");
        System.out.println("Linear Search 'Pisang': index " + idxLinear);

        // ===== ARRAYLIST 2D =====
        System.out.println("\n=== ARRAYLIST 2D ===");
        ArrayList<ArrayList<Integer>> matrix2D = new ArrayList<>();

        matrix2D.add(new ArrayList<>());
        matrix2D.add(new ArrayList<>());
        matrix2D.add(new ArrayList<>());

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c <= r + 1; c++) {
                matrix2D.get(r).add((r + 1) * (c + 1));
            }
        }
        printMatrix2D(matrix2D);

        // ===== SKENARIO APLIKASI NYATA =====
        System.out.println("\n=== SKENARIO APLIKASI NYATA ===");

        ArrayList<String[]> daftarBuku = new ArrayList<>();
        daftarBuku.add(new String[]{"Java Dasar", "Andi", "2020", "tersedia"});
        daftarBuku.add(new String[]{"Python Lanjut", "Budi", "2021", "tersedia"});
        daftarBuku.add(new String[]{"Algoritma", "Citra", "2019", "tersedia"});
        daftarBuku.add(new String[]{"Basis Data", "Dedi", "2018", "tersedia"});
        daftarBuku.add(new String[]{"Web Programming", "Eka", "2022", "tersedia"});

        pinjamBuku(daftarBuku, "Python Lanjut");
        kembalikanBuku(daftarBuku, "Python Lanjut");
        String[] bukuCari = cariBuku(daftarBuku, "Java Dasar");
        if (bukuCari != null) System.out.println("Buku ditemukan: " + bukuCari[0] + " - " + bukuCari[3]);

        System.out.println("\nDaftar buku tersedia:");
        for (String[] b : daftarBuku) {
            if (b[3].equals("tersedia"))
                System.out.printf("%-20s %-10s %-6s %-10s\n", b[0], b[1], b[2], b[3]);
        }

        // ===== PERFORMANCE COMPARISON =====
        System.out.println("\n=== PERFORMANCE COMPARISON ===");
        int[] arrPerf = new int[1_000_000];
        ArrayList<Integer> listPerf = new ArrayList<>();

        for (int k = 0; k < 1_000_000; k++) {
            arrPerf[k] = k;
            listPerf.add(k);
        }

        long start = System.nanoTime();
        int arrValue = arrPerf[500_000];
        long arrTime = System.nanoTime() - start;

        start = System.nanoTime();
        int listValue = listPerf.get(500_000);
        long listTime = System.nanoTime() - start;

        System.out.println("Akses array: " + arrTime + " ns, Akses list: " + listTime + " ns");
    }

    // ===== HELPER METHODS =====

    public static void printArrayList(ArrayList<?> list, String title) {
        System.out.println(title + ": " + list);
    }

    public static int linearSearch(ArrayList<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) return i;
        }
        return -1;
    }

    public static void printMatrix2D(ArrayList<ArrayList<Integer>> matrix) {
        for (ArrayList<Integer> row : matrix) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    public static boolean pinjamBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("tersedia")) {
                buku[3] = "dipinjam";
                System.out.println("Buku \"" + judul + "\" berhasil dipinjam.");
                return true;
            }
        }
        System.out.println("Buku \"" + judul + "\" tidak tersedia.");
        return false;
    }

    public static boolean kembalikanBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul) && buku[3].equals("dipinjam")) {
                buku[3] = "tersedia";
                System.out.println("Buku \"" + judul + "\" berhasil dikembalikan.");
                return true;
            }
        }
        System.out.println("Buku \"" + judul + "\" tidak ditemukan atau sudah tersedia.");
        return false;
    }

    public static String[] cariBuku(ArrayList<String[]> daftarBuku, String judul) {
        for (String[] buku : daftarBuku) {
            if (buku[0].equalsIgnoreCase(judul)) {
                return buku;
            }
        }
        return null;
    }

    public static double hitungRataRata(ArrayList<Integer> values) {
        if (values.isEmpty()) return 0;
        double total = 0;
        for (int v : values) total += v;
        return total / values.size();
    }
}
