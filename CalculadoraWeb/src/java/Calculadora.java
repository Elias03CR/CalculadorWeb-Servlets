package tu.paquete;

public final class Calculadora {

    private Calculadora() {
        // Evita instanciar (clase utilitaria)
    }

    public enum Operacion {
        SUMA("suma", "+"),
        RESTA("resta", "-"),
        MULTIPLICACION("multiplicacion", "×"),
        DIVISION("division", "÷");

        private final String key;
        private final String simbolo;

        Operacion(String key, String simbolo) {
            this.key = key;
            this.simbolo = simbolo;
        }

        public String getKey() { return key; }
        public String getSimbolo() { return simbolo; }

        public static Operacion fromKey(String key) {
            for (Operacion op : values()) {
                if (op.key.equalsIgnoreCase(key)) return op;
            }
            throw new IllegalArgumentException("Operación no válida: " + key);
        }
    }

    public static double operar(double a, double b, Operacion op) {
        switch (op) {
            case SUMA: return a + b;
            case RESTA: return a - b;
            case MULTIPLICACION: return a * b;
            case DIVISION:
                if (b == 0) throw new ArithmeticException("No se puede dividir entre 0.");
                return a / b;
            default:
                throw new IllegalArgumentException("Operación no válida.");
        }
    }
}
