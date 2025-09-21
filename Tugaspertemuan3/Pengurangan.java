public class Pengurangan {
    public static void main(String[] args) {
        int x, y, z;
        x = 42;
        y = x--;
        System.out.println("Setelah y = x--");
        System.out.println("Nilai x: " + x); 
        System.out.println("Nilai y: " + y); // Hasil: 42
        System.out.println("--------------------");

        z = --x;
        System.out.println("Setelah z = --x");
        System.out.println("Nilai x: " + x); // Hasil: 40
        System.out.println("Nilai z: " + z); // Hasil: 40
    }
}