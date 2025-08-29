import java.util.*;

public class Prompt {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> nomes = new ArrayList<>();

        while (true) {
            System.out.print(">");
            String linha = scanner.nextLine().trim();

            if (linha.equalsIgnoreCase("exit")) break;

            if (linha.startsWith("+")) {
                String nome = linha.substring(1).trim();
                if (!nome.isEmpty()) {
                    nomes.add(nome);
                }
            } else if (linha.startsWith("-")) {
                String nome = linha.substring(1).trim();
                nomes.remove(nome); // remove apenas a primeira ocorrência
            } else if (linha.equalsIgnoreCase("L")) {
                List<String> ordenados = new ArrayList<>(nomes);
                Collections.sort(ordenados, String.CASE_INSENSITIVE_ORDER);
                for (int i = 0; i < ordenados.size(); i++) {
                    System.out.printf("%d. %s%n", i + 1, ordenados.get(i));
                }
            } else {
                System.out.println("Comando inválido.");
            }
        }
        scanner.close();
    }
}
