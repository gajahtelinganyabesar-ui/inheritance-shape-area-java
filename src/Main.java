public class Main {
    public static void main(String[] args) {
        // objek setiap kelas turunan
        Circle circle = new Circle(7.0);          // Jari-jari 7
        Square square = new Square(4.0);          // Sisi 4
        Triangle triangle = new Triangle(6.0, 8.0); // Alas 6, Tinggi 8

        // luas setiap objek
        System.out.println("=== Hasil Perhitungan Luas Bentuk ===");

        // Luas Lingkaran
        double circleArea = circle.calculateArea();
        System.out.printf("Luas Lingkaran (r=7.0): %.2f\n", circleArea);

        // Luas Persegi
        double squareArea = square.calculateArea();
        System.out.printf("Luas Persegi (s=4.0): %.2f\n", squareArea);

        // Luas Segitiga
        double triangleArea = triangle.calculateArea();
        System.out.printf("Luas Segitiga (a=6.0, t=8.0): %.2f\n", triangleArea);

        System.out.println("=====================================");
    }
}