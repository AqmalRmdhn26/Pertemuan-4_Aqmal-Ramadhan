public class Latihan3 {
    public static void main(String[] args) {

        // Data
        int makan = 35000;
        int transport = 20000;
        int belanja = 45000;

        // Hitung total
        int total = makan + transport + belanja;

        // Hitung diskon 10%
        double diskon = total * 0.10;

        // Total setelah diskon
        double totalBayar = total - diskon;

        // Output
        System.out.println("=== LATIHAN 3 ===");
        System.out.println("Makan      : " + makan);
        System.out.println("Transport  : " + transport);
        System.out.println("Belanja    : " + belanja);
        System.out.println("------------------------");
        System.out.println("Total      : " + total);
        System.out.println("Diskon 10% : " + diskon);
        System.out.println("Bayar      : " + totalBayar);
    }
}