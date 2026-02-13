import java.util.Scanner;

public class Aluno {
    //atributos ou propriedades ou variáveis de instância (=objeto)
    //static int rm --> quando coloca static ele considera que não é um atributo do objeto
    int rm;
    String nome;
    String curso;
    double nota1;
    double nota2;

    public double calcularMedia(){
    //com static significa que é independente, não depende do Aluno; sem static significa que é dependente
    //não precisa usar parâmetro nesse caso pq os atributos da nota já estão declarados
        double media;
        media = (nota1 + nota2) / 2;
        return media;
    }

    public String status(){
        if (calcularMedia() >= 6){
            return "Aprovado";
        }
        return "Não aprovado";
    }
}
