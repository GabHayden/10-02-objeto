import java.util.Scanner;

public class Aprendizado {
    //atributos ou propriedade ou variaveis de instancia(=objeto)
    static String nome, curso;
    int rm;
    double nota1, nota2;

    public double Calcularmedia() {
        double media = (nota1+nota2)/2;
        return media;
    }

    public String status(){
        if (Calcularmedia()>=6){
            return "Aprovado";
        }
        return "Reprovado";
    }

}
