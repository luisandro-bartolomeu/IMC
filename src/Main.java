import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.print("Peso: ");
        double peso = 0;
        peso = scan.nextDouble();

        if(peso < 20) System.out.println("Abaixo do Peso");
        else if(peso >= 20 && peso <= 25) System.out.println("Peso ideal");
        else if(peso >= 30 && peso <= 35) System.out.println("Sobrepeso");
        else if(peso >= 35 && peso <= 40) System.out.println("Obesidade Moderada");
        else if(peso >= 40 && peso <= 50) System.out.println("Obesidade Mórbida");
        else if(peso > 50) System.out.println("Super-Obesidade");
    }
}
