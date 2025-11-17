import java.util.Scanner;

public class App {
    public static void main(String[] args)  {
        float n1, n2,n3,n4, media;
        Scanner teclado = new Scanner(System.in);
        System.out.println("coloque o primeiro numero: ");
        n1 = teclado.nextFloat();
        System.out.println("coloque o segundo numero: ");
        n2 = teclado.nextFloat();
        System.out.println("coloque o terceiro numero: ");
        n3 = teclado.nextFloat();
        System.out.println("coloque o quarto numero: ");
        n4 = teclado.nextFloat();
        
        media = new Media().calcularMedia(n1, n2, n3, n4);
        System.out.println("A media dos numeros é: " + media);
    }
}
