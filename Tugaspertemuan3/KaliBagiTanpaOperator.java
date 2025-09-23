public class KaliBagiTanpaOperator {

    public static void main(String[] args) {
        int angka = 20;

        System.out.println("Angka awal: " + angka);
        System.out.println("-------------------------------------");

        int hasilKali = angka << 1; 
        System.out.println("Hasil perkalian dengan 2 (angka << 1) : " + hasilKali);
        
        int hasilBagi = angka >> 1;
        System.out.println("Hasil pembagian dengan 2 (angka >> 1)  : " + hasilBagi);
        
        System.out.println("\n--- Contoh dengan angka ganjil ---");
        int angkaGanjil = 21;
        System.out.println("Angka awal: " + angkaGanjil);
        int hasilBagiGanjil = angkaGanjil >> 1;
        System.out.println("Hasil pembagian 21 dengan 2 adalah " + hasilBagiGanjil + " (pembagian integer)");

    }
}