import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aprendizado aluno = new Aprendizado();
        double  media;

        System.out.print("Nome: ");
        aluno.nome=sc.next();
        System.out.print("Curso: ");
        aluno.curso=sc.next();
        System.out.print("RM: ");
        aluno.rm=sc.nextInt();
        System.out.print("nota: ");
        aluno.nota1 = sc.nextDouble();
        System.out.print("nota 2: ");
        aluno.nota2 = sc.nextDouble();

        media = aluno.Calcularmedia();
        System.out.print("Media " + media);
        aluno.status();

    }
}
