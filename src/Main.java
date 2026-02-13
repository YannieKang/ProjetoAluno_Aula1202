import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Aluno a --> declaração de variável
        //a --> variável de referência
        //new --> gerador de objeto --> reserva memória
        //ALuno/Aluno() --> classe
        Aluno a = new Aluno();
        //System.out.println(a.nome);
        //. depois de a chama o atributo
        //toda string é inicializada com null
        //rm = 0; nome = null; curso = null
        Scanner sc = new Scanner(System.in);
        double media;
        String aprovacao;

        System.out.print("RM: ");
        a.rm = sc.nextInt();
        System.out.print("Nome: ");
        a.nome = sc.next();
        System.out.print("Curso: ");
        a.curso = sc.next();
        System.out.print("Nota 1: ");
        a.nota1 = sc.nextDouble();
        System.out.print("Nota 2: ");
        a.nota2 = sc.nextDouble();

        media = a.calcularMedia();
        System.out.println("Média: " + media);

        aprovacao = a.status();
        System.out.println(aprovacao);
    }
}
