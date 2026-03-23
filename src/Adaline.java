public class Adaline {

    double[] w;   // pesos
    double u;     // soma ponderada
    int y;        // saída após sign

    // Construtor já cria e inicializa pesos
    public Adaline(int numEntradas) {
        w = new double[numEntradas];

        for (int i = 0; i < numEntradas; i++) {
            w[i] = (Math.random() * 2) - 1;
        }
    }

    // Calcula a soma ponderada
    void calcularU(double[] entrada) {
        u = 0;
        for (int i = 0; i < entrada.length; i++) {
            u += entrada[i] * w[i];
        }
    }

    // Aplica função sinal
    void calcularY() {
        y = (u >= 0) ? 1 : -1;
    }

    // Regra LMS
    void atualizarPesos(double[] entrada, double target, double n) {
        double erro = target - u;

        for (int i = 0; i < w.length; i++) {
            w[i] = w[i] + n * erro * entrada[i];
        }
    }
}