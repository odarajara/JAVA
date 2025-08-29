public class Main {
    public static void main(String[] args) {
        /* O método de classe obterFuncionarios da classe
           Fabrica retorna um vetor de 100 objetos da
           classe Funcionario */
        Funcionario[] lista = Fabrica.obterFuncionarios();
        
        // TRECHO 1: Aumenta o salário de todos os funcionários em 5%
        for (Funcionario f : lista) {
            f.aumentarSalario(1.05);
        }
    }
}

class Funcionario {
    private static double INICIAL = 460.00;
    private int matricula;
    private String nome;
    private double salario;

    public Funcionario(int m, String n) {
        matricula = m;
        nome = n;
        salario = INICIAL;
    }

    public void aumentarSalario(double fatorAumento) {
        // TRECHO 2: Aplica o aumento ao salário
        salario *= fatorAumento;
    }
}
