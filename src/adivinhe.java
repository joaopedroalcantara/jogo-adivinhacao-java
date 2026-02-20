import java.util.Random;
import java.util.Scanner;

public class adivinhe {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        System.out.println("Adivinhe o numero de 0 a 100: ");

        int numeroCerto = new Random().nextInt(100);
        int tentativa = 0;
        int chute = 0;

        for (int i = 0; i < 5; i++){
        chute = leitura.nextInt();
        tentativa ++;

        if (chute > 100){
            System.out.println("Digite apenas numeros abaixo de 100. Recomece!");
            break;
        }

        if (chute < 0){
            System.out.println("Digite apenas numeros acima de 0. Recomece!");
            break;
        }

            if (chute == numeroCerto) {
                System.out.println("Parábens você acertou com " + tentativa + " numeros de tentativas!");
                break;
            } else if (chute < numeroCerto){
                System.out.println("Chute um pouco mais alto");
            } else{
                System.out.println("Chute um pouco mais baixo");
            }
        }
        if (tentativa == 5 && chute != numeroCerto) {
            System.out.println("Você não conseguiu acertar o número em 05 tentativas. O número era: " + numeroCerto);
        }




        }
    }