package fungsimatematikadenganfunctionbuatan;
import java.util.Scanner;
public class FungsiMatematikaDenganFunctionBuatan {
    public static final double PI_MANUAL = 3.1415926535;
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            tampilkanMenu();
            System.out.print("Pilih operasi (1-30) atau 0 untuk Keluar: ");
            if (!input.hasNextInt()) {
                System.out.println("\n❌ Input tidak valid! Silakan masukkan angka pilihan.");
                input.next();
                continue;
            }
            int pilihan = input.nextInt();
            input.nextLine();
            if (pilihan == 0) {
                System.out.println("Program selesai. Sampai jumpa! 👋");
                break;
            }
            try {
                switch (pilihan) {
                    case 1:
                        System.out.print("Angka 1: ");
                        double a1 = input.nextDouble();
                        System.out.print("Angka 2: ");
                        double b1 = input.nextDouble();
                        System.out.println("✅ Hasil: " + fungsiTambah(a1, b1));
                        break;
                    case 2:
                        System.out.print("Pembilang: ");
                        double a2 = input.nextDouble();
                        System.out.print("Penyebut: ");
                        double b2 = input.nextDouble();
                        System.out.println("✅ Hasil: " + fungsiBagiAman(a2, b2));
                        break;
                    case 3:
                        System.out.print("Basis: ");
                        double a3 = input.nextDouble();
                        System.out.print("Pangkat (bulat): ");
                        int n3 = input.nextInt();
                        System.out.println("✅ Hasil: " + fungsiPangkat(a3, n3));
                        break;
                    case 4:
                        System.out.print("Angka: ");
                        double a4 = input.nextDouble();
                        System.out.println("✅ Hasil: " + fungsiAkarKuadrat(a4));
                        break;
                    case 5:
                        System.out.print("Bilangan (n!): ");
                        int n5 = input.nextInt();
                        System.out.println("✅ Hasil: " + fungsiFaktorial(n5));
                        break;
                    case 6:
                        System.out.print("Angka: ");
                        double a6 = input.nextDouble();
                        System.out.println("✅ Hasil: " + fungsiMutlak(a6));
                        break;
                    case 7:
                        System.out.print("Angka: ");
                        double a7 = input.nextDouble();
                        System.out.println("✅ Hasil Floor: " + fungsiPembulatanBawah(a7));
                        break;
                    case 8:
                        System.out.print("Angka 1: ");
                        int a8 = input.nextInt();
                        System.out.print("Angka 2: ");
                        int b8 = input.nextInt();
                        System.out.println("✅ FPB: " + fungsiFPB(a8, b8));
                        break;
                    case 9:
                        System.out.print("Suku ke-N: ");
                        int n9 = input.nextInt();
                        System.out.println("✅ Fibonacci: " + fungsiFibonacci(n9));
                        break;
                    case 10:
                        System.out.print("Angka: ");
                        int n10 = input.nextInt();
                        System.out.println("✅ Prima? " + fungsiCekPrima(n10));
                        break;
                    case 11:
                        System.out.print("Angka: ");
                        int n11 = input.nextInt();
                        System.out.println("✅ Palindrom? " + fungsiCekPalindromAngka(n11));
                        break;
                    case 12:
                        System.out.print("Angka 1: ");
                        double a12 = input.nextDouble();
                        System.out.print("Angka 2: ");
                        double b12 = input.nextDouble();
                        System.out.println("✅ Max: " + fungsiMaxManual(a12, b12));
                        break;
                    case 13:
                        double[] data13 = inputDataArray(input, 5);
                        System.out.println("✅ Median: " + fungsiMedian(data13));
                        break;
                    case 14:
                        System.out.print("n (Total): ");
                        int n14 = input.nextInt();
                        System.out.print("k (Pilih): ");
                        int k14 = input.nextInt();
                        System.out.println("✅ P(n,k): " + fungsiPermutasi(n14, k14));
                        break;
                    case 15:
                        System.out.print("Angka 1: ");
                        int a15 = input.nextInt();
                        System.out.print("Angka 2: ");
                        int b15 = input.nextInt();
                        System.out.println("✅ KPK: " + fungsiKPK(a15, b15));
                        break;
                    case 16:
                        System.out.print("x1: ");
                        double x16 = input.nextDouble();
                        System.out.print("y1: ");
                        double y16 = input.nextDouble();
                        System.out.print("x2: ");
                        double x26 = input.nextDouble();
                        System.out.print("y2: ");
                        double y26 = input.nextDouble();
                        System.out.println("✅ Jarak 2D: " + fungsiJarakEuclidean2D(x16, y16, x26, y26));
                        break;
                    case 17:
                        System.out.print("Jari-jari: ");
                        double r17 = input.nextDouble();
                        System.out.println("✅ Volume Bola: " + fungsiVolumeBola(r17));
                        break;
                    case 18:
                        System.out.print("Jari-jari: ");
                        double r18 = input.nextDouble();
                        System.out.print("Tinggi: ");
                        double h18 = input.nextDouble();
                        System.out.println("✅ Volume Kerucut: " + fungsiVolumeKerucut(r18, h18));
                        break;
                    case 19:
                        System.out.print("Angka 1: ");
                        double a19 = input.nextDouble();
                        System.out.print("Angka 2: ");
                        double b19 = input.nextDouble();
                        System.out.println("✅ Min: " + fungsiMinManual(a19, b19));
                        break;
                    case 20:
                        System.out.print("n (Total): ");
                        int n20 = input.nextInt();
                        System.out.print("k (Pilih): ");
                        int k20 = input.nextInt();
                        System.out.println("✅ C(n,k): " + fungsiKombinasi(n20, k20));
                        break;
                    case 21:
                        double[] data21 = inputDataArray(input, 5);
                        System.out.println("✅ Deviasi Standar: " + fungsiDeviasiStandar(data21));
                        break;
                    case 22:
                        double[] data22 = inputDataArray(input, 5);
                        System.out.println("✅ Rentang Data: " + fungsiRentangData(data22));
                        break;
                    case 23:
                        int[] data23 = inputDataArrayInt(input, 5);
                        System.out.println("✅ Modus: " + fungsiModus(data23));
                        break;
                    case 24:
                        int[] data24 = inputDataArrayInt(input, 5);
                        System.out.println("✅ Unik? " + fungsiCekUnikArray(data24));
                        break;
                    case 25:
                        System.out.print("Angka: ");
                        int num25 = input.nextInt();
                        System.out.print("Kelipatan dari: ");
                        int n25 = input.nextInt();
                        System.out.println("✅ Kelipatan? " + fungsiCekKelipatanN(num25, n25));
                        break;
                    case 26:
                        System.out.print("Sisi a: ");
                        double a26 = input.nextDouble();
                        System.out.print("Sisi b: ");
                        double b26 = input.nextDouble();
                        System.out.print("Tinggi: ");
                        double t26 = input.nextDouble();
                        System.out.println("✅ Luas Trapesium: " + fungsiLuasTrapesium(a26, b26, t26));
                        break;
                    case 27:
                        System.out.print("Jari-jari: ");
                        double r27 = input.nextDouble();
                        System.out.print("Tinggi: ");
                        double t27 = input.nextDouble();
                        System.out.println("✅ Luas Permukaan Tabung: " + fungsiLuasPermukaanTabung(r27, t27));
                        break;
                    case 28:
                        System.out.print("x1: ");
                        double x128 = input.nextDouble();
                        System.out.print("y1: ");
                        double y128 = input.nextDouble();
                        System.out.print("z1: ");
                        double z128 = input.nextDouble();
                        System.out.print("x2: ");
                        double x228 = input.nextDouble();
                        System.out.print("y2: ");
                        double y228 = input.nextDouble();
                        System.out.print("z2: ");
                        double z228 = input.nextDouble();
                        System.out.println("✅ Jarak 3D: " + fungsiJarakEuclidean3D(x128, y128, z128, x228, y228, z228));
                        break;
                    case 29:
                        System.out.print("Angka Desimal: ");
                        int n29 = input.nextInt();
                        System.out.println("✅ Biner: " + fungsiKonversiDesimalKeBiner(n29));
                        break;
                    case 30:
                        System.out.print("Basis: ");
                        double a30 = input.nextDouble();
                        System.out.print("Pangkat (Negatif): ");
                        int n30 = input.nextInt();
                        System.out.println("✅ Hasil: " + fungsiPangkatNegatif(a30, n30));
                        break;
                    default:
                        System.out.println("\n❌ Pilihan di luar jangkauan (1-30).");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("\n❌ ERROR INPUT: Masukkan format angka yang benar (gunakan koma ',' untuk desimal).");
                input.nextLine();
            } catch (Exception e) {
                System.out.println("\n❌ Terjadi kesalahan perhitungan: " + e.getMessage());
            }
            System.out.println("----------------------------------------");
        }
        input.close();
    }
    public static double[] inputDataArray(Scanner input, int size) {
        System.out.println("Masukkan " + size + " data: ");
        double[] data = new double[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            data[i] = input.nextDouble();
        }
        return data;
    }
    public static int[] inputDataArrayInt(Scanner input, int size) {
        System.out.println("Masukkan " + size + " data (Bulat): ");
        int[] data = new int[size];
        for (int i = 0; i < size; i++) {
            System.out.print("Data ke-" + (i + 1) + ": ");
            data[i] = input.nextInt();
        }
        return data;
    }
    public static void fungsiSortingArrayManual(double[] data) {
        int n = data.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (data[j] > data[j + 1]) {
                    double temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }
    public static double fungsiTambah(double a, double b) {
        if (a < -1_000_000 || b > 1_000_000) {
            System.out.print("[Info: Angka besar] -> ");
        }
        return a + b;
    }
    public static double fungsiBagiAman(double a, double b) {
        if (b == 0) {
            System.out.println("ERROR: Pembagi nol!");
            return Double.NaN;
        } else {
            return a / b;
        }
    }
    public static double fungsiPangkat(double base, int exp) {
        if (exp < 0) {
            return 1 / fungsiPangkat(base, (int) fungsiMutlak(exp));
        }
        double hasil = 1;
        for (int i = 0; i < exp; i++) {
            hasil = hasil * base;
        }
        return hasil;
    }
    public static double fungsiAkarKuadrat(double n) {
        if (n < 0) {
            System.out.println("ERROR: Angka harus positif!");
            return Double.NaN;
        }
        double x = n / 2;
        double error;
        do {
            double temp = x;
            x = 0.5 * (temp + (n / temp));
            error = fungsiMutlak(x - temp);
        } while (error > 0.000001);
        return x;
    }
    public static long fungsiFaktorial(int n) {
        if (n < 0) {
            System.out.println("ERROR: Harus bilangan cacah!");
            return 0;
        }
        long hasil = 1;
        for (int i = 1; i <= n; i++) {
            hasil = hasil * i;
        }
        return hasil;
    }
    public static double fungsiMutlak(double n) {
        if (n < 0) {
            return n * -1;
        } else {
            return n;
        }
    }
    public static int fungsiPembulatanBawah(double n) {
        int hasil = (int) n;
        if (n < 0 && n != hasil) {
            return hasil - 1;
        }
        return hasil;
    }
    public static int fungsiFPB(int a, int b) {
        a = (int) fungsiMutlak(a);
        b = (int) fungsiMutlak(b);
        while (b != 0) {
            int sisa = a % b;
            a = b;
            b = sisa;
        }
        return a;
    }
    public static long fungsiFibonacci(int n) {
        if (n < 0) {
            return 0;
        }
        if (n <= 1) {
            return n;
        }
        long f0 = 0, f1 = 1, hasil = 0;
        for (int i = 2; i <= n; i++) {
            hasil = f0 + f1;
            f0 = f1;
            f1 = hasil;
        }
        return hasil;
    }
    public static boolean fungsiCekPrima(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i <= (int) fungsiAkarKuadrat(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static boolean fungsiCekPalindromAngka(int n) {
        int original = n;
        int reversed = 0;
        while (n != 0) {
            int digit = n % 10;
            reversed = reversed * 10 + digit;
            n /= 10;
        }
        return original == reversed;
    }
    public static double fungsiMaxManual(double a, double b) {
        if (a > b) {
            return a;
        } else {
            return b;
        }
    }
    public static double fungsiMedian(double[] data) {
        fungsiSortingArrayManual(data);
        int n = data.length;
        if (n == 0) {
            return 0;
        }
        if (n % 2 != 0) {
            return data[n / 2];
        } else {
            int mid1 = (n / 2) - 1;
            int mid2 = (n / 2);
            return (data[mid1] + data[mid2]) / 2.0;
        }
    }
    public static long fungsiPermutasi(int n, int k) {
        if (n < k || k < 0) {
            System.out.println("Error: n harus >= k, k>=0");
            return 0;
        }
        long nFaktorial = fungsiFaktorial(n);
        long nMinusKFaktorial = fungsiFaktorial(n - k);
        return (long) fungsiBagiAman(nFaktorial, nMinusKFaktorial);
    }
    public static long fungsiKPK(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        int absA = (int) fungsiMutlak(a);
        int absB = (int) fungsiMutlak(b);
        return (long) (absA * absB) / fungsiFPB(absA, absB);
    }
    public static double fungsiJarakEuclidean2D(double x1, double y1, double x2, double y2) {
        if (x1 == x2 && y1 == y2) {
            return 0;
        }
        double dx = x2 - x1;
        double dy = y2 - y1;
        double kuadrat_jarak = fungsiPangkat(dx, 2) + fungsiPangkat(dy, 2);
        return fungsiAkarKuadrat(kuadrat_jarak);
    }
    public static double fungsiVolumeBola(double r) {
        if (r < 0) {
            System.out.println("Jari-jari negatif!");
            return 0;
        }
        return fungsiBagiAman(4 * PI_MANUAL * fungsiPangkat(r, 3), 3);
    }
    public static double fungsiVolumeKerucut(double r, double h) {
        if (r < 0 || h < 0) {
            System.out.println("Jari-jari/tinggi negatif!");
            return 0;
        }
        return fungsiBagiAman(PI_MANUAL * fungsiPangkat(r, 2) * h, 3);
    }
    public static double fungsiMinManual(double a, double b) {
        if (a < b) {
            return a;
        } else {
            return b;
        }
    }
    public static long fungsiKombinasi(int n, int k) {
        if (n < k || k < 0) {
            System.out.println("Error: n harus >= k, k>=0");
            return 0;
        }
        long nFaktorial = fungsiFaktorial(n);
        long kFaktorial = fungsiFaktorial(k);
        long nMinusKFaktorial = fungsiFaktorial(n - k);
        return (long) fungsiBagiAman(nFaktorial, kFaktorial * nMinusKFaktorial);
    }
    public static double fungsiDeviasiStandar(double[] data) {
        int n = data.length;
        if (n <= 1) {
            return 0;
        }
        double sum = 0;
        for (double d : data) {
            sum += d;
        }
        double mean = fungsiBagiAman(sum, n);
        double variansi_sum = 0;
        for (double d : data) {
            variansi_sum += fungsiPangkat(d - mean, 2);
        }
        double variansi = fungsiBagiAman(variansi_sum, n - 1);
        return fungsiAkarKuadrat(variansi);
    }
    public static double fungsiRentangData(double[] data) {
        if (data.length == 0) {
            return 0;
        }
        double min = data[0];
        double max = data[0];
        for (double d : data) {
            if (d > max) {
                max = d;
            }
            if (d < min) {
                min = d;
            }
        }
        return max - min;
    }
    public static int fungsiModus(int[] data) {
        int maxCount = 0;
        int modus = 0;
        for (int i = 0; i < data.length; i++) {
            int count = 0;
            for (int j = 0; j < data.length; j++) {
                if (data[j] == data[i]) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                modus = data[i];
            }
        }
        return modus;
    }
    public static boolean fungsiCekUnikArray(int[] data) {
        for (int i = 0; i < data.length; i++) {
            for (int j = i + 1; j < data.length; j++) {
                if (data[i] == data[j]) {
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean fungsiCekKelipatanN(int num, int n) {
        if (n == 0) {
            System.out.println("Error: N tidak boleh nol");
            return false;
        }
        return num % n == 0;
    }
    public static double fungsiLuasTrapesium(double a, double b, double t) {
        if (a <= 0 || b <= 0 || t <= 0) {
            System.out.println("Dimensi harus positif!");
            return 0;
        }
        return fungsiBagiAman(1, 2) * (a + b) * t;
    }
    public static double fungsiLuasPermukaanTabung(double r, double t) {
        if (r <= 0 || t <= 0) {
            System.out.println("Dimensi harus positif!");
            return 0;
        }
        return 2 * PI_MANUAL * r * (r + t);
    }
    public static double fungsiJarakEuclidean3D(double x1, double y1, double z1, double x2, double y2, double z2) {
        double dx2 = fungsiPangkat(x2 - x1, 2);
        double dy2 = fungsiPangkat(y2 - y1, 2);
        double dz2 = fungsiPangkat(z2 - z1, 2);
        double kuadrat_jarak = dx2 + dy2 + dz2;
        return fungsiAkarKuadrat(kuadrat_jarak);
    }
    public static String fungsiKonversiDesimalKeBiner(int desimal) {
        if (desimal == 0) {
            return "0";
        }
        if (desimal < 0) {
            System.out.println("Hanya mendukung desimal positif!");
            return "";
        }
        String biner = "";
        while (desimal > 0) {
            int sisa = desimal % 2;
            biner = sisa + biner;
            desimal = desimal / 2;
        }
        return biner;
    }
    public static double fungsiPangkatNegatif(double base, int exp) {
        if (exp >= 0) {
            System.out.println("Pangkat harus negatif!");
            return fungsiPangkat(base, exp);
        }
        return fungsiBagiAman(1, fungsiPangkat(base, (int) fungsiMutlak(exp)));
    }
    public static void tampilkanMenu() {
        System.out.println("\n=== 30 FUNGSI MATEMATIKA TANPA FUNGSI BAWAAN JAVA ===");
        System.out.println("--- Kelompok A: Ganti Math & Dasar (1-7) ---");
        System.out.println("1. Penjumlahan");
        System.out.println("2. Pembagian Aman");
        System.out.println("3. Pangkat (Loop)");
        System.out.println("4. Akar Kuadrat (Newton)");
        System.out.println("5. Faktorial");
        System.out.println("6. Nilai Mutlak");
        System.out.println("7. Pembulatan Bawah (Floor)");
        System.out.println("--- Kelompok B: Teori Bilangan & Algoritma (8-14) ---");
        System.out.println("8. FPB (Euclidean)");
        System.out.println("9. Fibonacci ke-N");
        System.out.println("10. Cek Prima");
        System.out.println("11. Cek Palindrom Angka");
        System.out.println("12. Max Manual");
        System.out.println("13. Median");
        System.out.println("14. Permutasi");
        System.out.println("--- Kelompok C: Lanjutan & Geometri (15-30) ---");
        System.out.println("15. KPK");
        System.out.println("16. Jarak Euclidean 2D");
        System.out.println("17. Volume Bola");
        System.out.println("18. Volume Kerucut");
        System.out.println("19. Min Manual");
        System.out.println("20. Kombinasi");
        System.out.println("21. Deviasi Standar Sampel");
        System.out.println("22. Rentang Data");
        System.out.println("23. Modus");
        System.out.println("24. Cek Unik Array");
        System.out.println("25. Cek Kelipatan N");
        System.out.println("26. Luas Trapesium");
        System.out.println("27. Luas Permukaan Tabung");
        System.out.println("28. Jarak 3D Euclidean");
        System.out.println("29. Konversi Desimal ke Biner");
        System.out.println("30. Pangkat Negatif");
        System.out.println("0. Keluar");
    }
}