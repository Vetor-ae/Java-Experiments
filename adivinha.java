import java.util.Random;
import java.util.Scanner;
// Eis um pequeno joguinho de advinhação feito em terminal
public class adivinha{
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
        Random generator = new Random(); 

        int tentativas = 0;
        int num = generator.nextInt(101);  // A maquina escolhe um número aleatório entre 0 e 100
        System.out.println("Estou pensando em um numero de 0 a 100. Advinhe qual e");
        int user = scan.nextInt(); // Solicita a  entrada do usuário no terminal
        //repete o seguinte ciclo até o usuário acertar o número que a máquina sorteou
        do { 
            if(user > num){                                               
                System.out.println("Esse não! Ele e menor");
            }
            else{                                              
                System.out.println("Esse não! Ele e maior");
            }
              tentativas++; // conta a quantidade de tentativas do usuário
              user = scan.nextInt();
        } while (user != num); 
        System.out.printf("Parabens!!! Voce acertou em %d tentativas%n", tentativas); // Parabeniza o usuário e finaliza o ciclo
        scan.close();
        System.exit(0);
    }
}