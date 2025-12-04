import java.util.Scanner;

public class SistemaEscolar {
    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        // Arrays para armazenar as 8 notas anuais
        double[] notas = new double[8];
        
        System.out.println("=== SISTEMA DE CÁLCULO DE MÉDIAS ESCOLARES ===\n");
        System.out.println("Por favor, insira as 8 notas anuais do aluno:");
        System.out.println("(4 notas por semestre, 2 por bimestre)\n");
        
        // Entrada das notas
        for (int i = 0; i < 8; i++) {
            do {
                System.out.print("Nota " + (i + 1) + ": ");
                notas[i] = entrada.nextDouble();
                
                if (notas[i] < 0 || notas[i] > 10) {
                    System.out.println("Erro! A nota deve estar entre 0 e 10. Tente novamente.");
                }
            } while (notas[i] < 0 || notas[i] > 10);
        }
        
        // Cálculo das médias bimestrais
        double mediaBimestre1 = (notas[0] + notas[1]) / 2;
        double mediaBimestre2 = (notas[2] + notas[3]) / 2;
        double mediaBimestre3 = (notas[4] + notas[5]) / 2;
        double mediaBimestre4 = (notas[6] + notas[7]) / 2;
        
        // Cálculo das médias semestrais
        double mediaSemestre1 = (mediaBimestre1 + mediaBimestre2) / 2;
        double mediaSemestre2 = (mediaBimestre3 + mediaBimestre4) / 2;
        
        // Cálculo da média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;
        
        // Apresentação dos resultados
        exibirResultados(notas, mediaBimestre1, mediaBimestre2, mediaBimestre3, 
                         mediaBimestre4, mediaSemestre1, mediaSemestre2, mediaFinal);
        
        entrada.close();
    }
    
    public static void exibirResultados(double[] notas, double mb1, double mb2, 
                                         double mb3, double mb4, double ms1, 
                                         double ms2, double mediaFinal) {
        System.out.println("\n");
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║            RESULTADO FINAL DO ALUNO                        ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        
        // Exibir notas individuais
        System.out.println("║ NOTAS INDIVIDUAIS:                                         ║");
        System.out.println("║ 1º Bimestre: " + String.format("%.1f", notas[0]) + " | " + 
                           String.format("%.1f", notas[1]) + "                                   ║");
        System.out.println("║ 2º Bimestre: " + String.format("%.1f", notas[2]) + " | " + 
                           String.format("%.1f", notas[3]) + "                                   ║");
        System.out.println("║ 3º Bimestre: " + String.format("%.1f", notas[4]) + " | " + 
                           String.format("%.1f", notas[5]) + "                                   ║");
        System.out.println("║ 4º Bimestre: " + String.format("%.1f", notas[6]) + " | " + 
                           String.format("%.1f", notas[7]) + "                                   ║");
        
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ MÉDIAS BIMESTRAIS:                                         ║");
        System.out.println("║ 1º Bimestre: " + String.format("%-6.2f", mb1) + "                                      ║");
        System.out.println("║ 2º Bimestre: " + String.format("%-6.2f", mb2) + "                                      ║");
        System.out.println("║ 3º Bimestre: " + String.format("%-6.2f", mb3) + "                                      ║");
        System.out.println("║ 4º Bimestre: " + String.format("%-6.2f", mb4) + "                                      ║");
        
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ MÉDIAS SEMESTRAIS:                                         ║");
        System.out.println("║ 1º Semestre:  " + String.format("%-6.2f", ms1) + "                                      ║");
        System.out.println("║ 2º Semestre:  " + String.format("%-6.2f", ms2) + "                                      ║");
        
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ MÉDIA FINAL:  " + String.format("%-6.2f", mediaFinal) + "                                      ║");
        
        // Determinar situação do aluno
        String situacao = mediaFinal >= 6.0 ? "APROVADO" : "REPROVADO";
        String resultado = mediaFinal >= 6.0 ? "✓" : "✗";
        
        System.out.println("║ SITUAÇÃO:     " + resultado + " " + situacao + 
                           String.format("%28s", "") + "║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
