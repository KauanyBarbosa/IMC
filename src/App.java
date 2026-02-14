import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in); 

        System.out.print("Digite o seu peso: ");
        double peso = leitor.nextDouble(); 

        System.out.print("Digite a sua altura: ");
        double altura = leitor.nextDouble(); 

        leitor.close(); 


        double imc = peso/(altura*altura);
        

        if (imc < 18.5) {
            System.out.println("Classificação: Abaixo do peso");
        } else if (imc < 25.0) {
            System.out.println("Classificação: Peso Normal");
        } else if (imc < 30.0) {
            System.out.println("Classificação: Excesso de Peso");
        } else if (imc < 35.0) {
            System.out.println("Classificação: Obesidade Classe I");
        } else if (imc < 40.0) {
            System.out.println("Classificação: Obesidade Classe II");
        } else {
            System.out.println("Classificação: Obesidade Classe III");
        }
    }
}
