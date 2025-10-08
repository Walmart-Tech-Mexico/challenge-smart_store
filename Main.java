public class Main {
    public static void main(String[] args) {
        // Reto para el desarrollador:
        // 1. Implementar la lógica para leer datos de sensores reales en lugar de simularlos.
        // 2. Expandir la función 'tomarDecision' para manejar más categorías y pesos de productos.
        // 3. Agregar manejo de errores y excepciones para los sensores.
        // 4. Permitir la configuración de umbrales de peso y categorías a través de un archivo de configuración.

        System.out.println("Reto: Smart Store - Decisiones Automatizadas");

        // Simulación inicial (reemplazar con lectura de sensores reales)
        String categoriaProducto = simularLecturaSensorCategoria();
        double pesoProducto = simularLecturaSensorPeso();

        // Llamada inicial a la función de toma de decisiones
        tomarDecision(categoriaProducto, pesoProducto);
    }

    // Simulación de lectura de sensor de categoría (DEBE SER REEMPLAZADO)
    public static String simularLecturaSensorCategoria() {
        // TODO: Implementar la lectura real del sensor de categoría
        String[] categorias = {"Electrónicos", "Ropa", "Alimentos", "Hogar"};
        int indice = (int) (Math.random() * categorias.length);
        System.out.println("ADVERTENCIA: Usando simulación de sensor de categoría.");
        return categorias[indice];
    }

    // Simulación de lectura de sensor de peso (DEBE SER REEMPLAZADO)
    public static double simularLecturaSensorPeso() {
        // TODO: Implementar la lectura real del sensor de peso
        System.out.println("ADVERTENCIA: Usando simulación de sensor de peso.");
        return Math.random() * 10; // Peso entre 0 y 10 kg
    }

    // Toma de decisiones basada en la categoría y el peso del producto
    public static void tomarDecision(String categoria, double peso) {
        System.out.println("Categoría detectada: " + categoria);
        System.out.println("Peso detectado: " + peso + " kg");

        // TODO: Expandir la lógica de decisión para cubrir más casos
        if (categoria.equals("Alimentos") && peso < 2) {
            System.out.println("Abrir caja para alimentos ligeros.");
        } else if (categoria.equals("Electrónicos")) {
            System.out.println("Ajustar luces para inspección de electrónicos.");
        } else {
            System.out.println("Procesamiento estándar.");
        }
    }
}