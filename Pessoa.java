public class Pessoa {
    private String nome;
    public Pessoa(String n) { nome=n; }
    public void setNome(String nome) { nome=nome; }
    public String getNome() {
      return nome.toLowerCase()+nome.length();
    }
  }
  // e outro código que acessa Pessoa:
  Pessoa p = new Pessoa();
  p.setNome("Ana");
  System.out.print(p.getNome()); {
    
}
