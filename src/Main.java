public class Main {
    public static void main(String[] args) {
        // 1. Declarar variables (usar double para precisión)
        double lado1 = 5.0; // Ejemplo
        double lado2 = 6.0; // Ejemplo
        double lado3 = 7.0; // Ejemplo

        // 2. Cálculo del Perímetro
        double perimetro = lado1 + lado2 + lado3;

        // 3. Cálculo del Semi-perímetro (s)
        double s = perimetro / 2;

        // 4. Cálculo del Área (Fórmula de Herón, usando Math.sqrt)
        double area = Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));

        // 5. Mostrar resultados
        System.out.println("Perímetro: " + perimetro);
        System.out.println("Área: " + area);
    }
}
