package funcionario;

public class TesteFuncionario {
    public static void main(String[] args) {
        try {
            Funcionario f1 = new Funcionario("Bruno", 1500.0);
            Funcionario f2 = new Funcionario("Odara", 1800.0);
            Funcionario f3 = new Funcionario("Gabriel", 2000.0);

            System.out.println("Funcionário 1: " + f1.getNome() + " | Matrícula: " + f1.getMatricula());
            System.out.println("Funcionário 2: " + f2.getNome() + " | Matrícula: " + f2.getMatricula());
            System.out.println("Funcionário 3: " + f3.getNome() + " | Matrícula: " + f3.getMatricula());

            // Testando nome inválido
            f1.setNome("Nome muito longo que ultrapassa os 40 caracteres permitidos!");

        } catch (IllegalArgumentException e) {
            System.out.println("Erro no nome: " + e.getMessage());
        }

        try {
            // Testando salário abaixo do mínimo
            Funcionario f4 = new Funcionario("Carlos", 300.0);
        } catch (ViolacaoCltException e) {
            System.out.println("Erro no salário: " + e.getMessage() + " | Artigo: " + e.getArtigoClt());
        }

        try {
            // Testando aumento abusivo
            Funcionario f5 = new Funcionario("Lucia", 1000.0);
            f5.setSalario(1200.0);  // 20% de aumento
        } catch (AumentoAbsurdoException e) {
            System.out.println("Erro de aumento: " + e.getMessage());
        }
    }
}
