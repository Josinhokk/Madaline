public class Main {

    static void main() {

        double n = 0.01;               // taxa de aprendizado
        int numEntradas = 3;
        int numNeuronios = 2;

        // IMPORTANTE: usando -1 e +1
        double[][] matriz = {
                {-1, 0, 0, -1},
                {-1, 1, 0,  1},
                {-1, 0, 1,  1},
                {-1, 1, 1,  -1}
        };

        Adaline[] neuronios = new Adaline[numNeuronios];

        // Instanciando neurônios
        for (int i = 0; i < numNeuronios; i++) {
            neuronios[i] = new Adaline(numEntradas);
        }

        int epocas = 0;

        while (epocas < 1000) {
            epocas++;

            // 🔹 Treinamento por AMOSTRA
            for (int linha = 0; linha < matriz.length; linha++) {

                double[] entrada = new double[numEntradas];
                for (int coluna = 0; coluna < numEntradas; coluna++) {
                    entrada[coluna] = matriz[linha][coluna];
                }

                double target = matriz[linha][3];

                //Cada neurônio calcula u e y
                for (Adaline neuronio : neuronios) {
                    neuronio.calcularU(entrada);
                    neuronio.calcularY();   // sign(u) -> saida da soma aplicada a função sinal
                }

                //Calcular saída final
                int yFinal = calcularYFinal(neuronios);

                //atualiza caso errado
                if (yFinal != target) {

                    int indiceEscolhido = escolherNeuronio(neuronios);

                    // Atualiza o escolhido
                    neuronios[indiceEscolhido]
                            .atualizarPesos(entrada, target, n);
                }
            }

            // 🔹 Apenas para visualizar
            System.out.println("Época: " + epocas);
            for (int i = 0; i < neuronios.length; i++) {
                System.out.print("Neurônio " + i + " pesos: ");
                for (double peso : neuronios[i].w) {
                    System.out.printf("[%.4f] ", peso);
                }
                System.out.println();
            }
            System.out.println("----------------------");
        }
    }

    // Votação final
    static int calcularYFinal(Adaline[] neuronios) {
        double soma = 0;
        for (Adaline n : neuronios) {
            soma += n.y;
        }
        return (soma >= 0) ? 1 : -1;
    }

    // Escolhe neurônio com menor |u|
    static int escolherNeuronio(Adaline[] neuronios) {

        double menor = Math.abs(neuronios[0].u);
        int indice = 0;

        for (int i = 1; i < neuronios.length; i++) {
            double atual = Math.abs(neuronios[i].u);

            if (atual < menor) {
                menor = atual;
                indice = i;
            }
        }

        return indice;
    }
}