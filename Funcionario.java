public class Funcionario {
    private static double salarioMinimo = 1412.00; // Exemplo de salário mínimo vigente
    private final int matricula;
    private String nome;
    private double salario;

    public Funcionario(int matricula, String nome, double salario) {
        this.matricula = (matricula >= 1 && matricula <= 1000) ? matricula : 999;
        setNome(nome);
        setSalario(salario);
    }

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && nome.trim().length() > 3 && nome.trim().length() <= 40) {
            this.nome = nome.trim().toUpperCase();
        } else {
            this.nome = "FULANO DA SILVA";
        }
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= salarioMinimo && salario <= 18000) {
            this.salario = salario;
        } else {
            this.salario = salarioMinimo;
        }
    }

    public static double getSalarioMinimo() {
        return salarioMinimo;
    }

    public static void setSalarioMinimo(double novoSalarioMinimo) {
        if (novoSalarioMinimo > 0) {
            salarioMinimo = novoSalarioMinimo;
        }
    }
}
