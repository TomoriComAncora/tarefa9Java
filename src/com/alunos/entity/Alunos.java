package com.alunos.entity;

public class Alunos {
  private String nome;
  private String cpf;
  private String escola;
  private double[] nota;
  private double media;
  private int quantidadeDeNotas = 0;

  public Alunos(String nome, String cpf, String escola, int quantidadeDeNotas) throws Exception {
    if (nome.isEmpty()) {
      throw new Exception("Nome inválido");
    }
    this.nome = nome;
    this.cpf = validarCpf(cpf);
    if (escola.isEmpty()) {
      throw new Exception("Escola inválida");
    }
    this.escola = escola;
    if(quantidadeDeNotas < 1){
        throw new Exception("O aluno precisa ter no mínimo 1 nota");
    }
    this.nota = new double[quantidadeDeNotas];
  }

  public void informacoesPessoais() {
    System.out.println("Nome: " + nome + ".\nCPF: " + cpf + ".");
  }

  public void informacoesAcademicas(){
    System.out.println("O(a) aluno(a): " + nome + " da escola: " + escola + " fez: " + quantidadeDeNotas + " provas e tem a média de: " + media);
  }

  private String validarCpf(String cpf) throws Exception {
    String cpfLimpo = cpf.replaceAll("\\D", "");
    if (cpfLimpo.length() < 11) {
      throw new Exception("CPF inválido");
    }
    return cpfLimpo;
  }

  public void addNotas(double notas) {
    nota[quantidadeDeNotas] = notas;
    quantidadeDeNotas++;
  }

  public double[] getNota() {
    return nota;
  }

  public String getNome(){
      return nome;
  }

  public void setMedia(double media) throws Exception{
      this.media = validarMedia(media);
  }

  public double getMedia(){
      return media;
  }

  private double validarMedia(double media) throws Exception{
      if(media < 0 || media > 10){
          throw new Exception("Média inválida");
      }
      return media;
  }
}
