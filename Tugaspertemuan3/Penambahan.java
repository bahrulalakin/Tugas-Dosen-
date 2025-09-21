
public class Penambahan {
    public static void main(String[] args) {
        int x, y, z;
        x = 42;
        y = x++;
        z = ++x;
        System.out.println("Setelah z = ++x");
        System.out.println("Nilai x: " + x); 
        System.out.println("Nilai z: " + z); 
    }
}
