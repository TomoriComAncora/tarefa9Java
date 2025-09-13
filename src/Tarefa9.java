import com.alunos.entity.Alunos;

import java.util.Scanner;

public class Tarefa9 {
  public static void main(String[] args) throws Exception {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Quantos alunos você quer cadastrar?");
    int quantidadeDeAlunos = scanner.nextInt();
    scanner.nextLine();

    Alunos[] alunos = new Alunos[quantidadeDeAlunos];

    if (quantidadeDeAlunos < 1) {
      throw new Exception("Precisa ter pelo menos 1 aluno");
    } else {
      for (int i = 0; i < alunos.length; i++) {
        System.out.println("Digite o nome do aluno: ");
        String nome = scanner.nextLine();
        System.out.println("Digite o CPF do aluno: ");
        String cpf = scanner.nextLine();
        System.out.println("Digite o nome da escola do aluno: ");
        String escola = scanner.nextLine();
        System.out.println("Quantas notas esse aluno tem? ");
        int quantidadeDeNotas = scanner.nextInt();

        Alunos aluno = new Alunos(nome, cpf, escola, quantidadeDeNotas);
        System.out.println("Digite as notas do(a) aluno(a): " + aluno.getNome() + ".");
        for (int j = 0; j < quantidadeDeNotas; j++) {
          System.out.println("Nota(" + (j + 1) + "): ");
          double nota = scanner.nextDouble();
          scanner.nextLine();
          if (nota < 0 || nota > 10) {
            throw new Exception("Nota inválida");
          }
          aluno.addNotas(nota);
        }
        double[] notas = aluno.getNota();
        double soma = 0;
        for (int k = 0; k < notas.length; k++) {
          System.out.println("nota(" + (k + 1) + "): " + notas[k]);
          soma += notas[k];
          aluno.setMedia(soma / quantidadeDeNotas);
          System.out.println(aluno.getMedia() + " soma: " + soma);
        }
        alunos[i] = aluno;
      }
      for (Alunos aluno : alunos) {
        System.out.println("------------------------");
        aluno.informacoesPessoais();
        aluno.informacoesAcademicas();
      }
    }
  }
}
