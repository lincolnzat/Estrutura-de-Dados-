import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class Fila
{
    static Queue<Integer> codigo = new LinkedList<>();
    static Scanner scanner = new Scanner(System.in);
    static Random num = new Random();
    public static void main(String[] args) 
    {
        Menu();
    }

    static void Menu()
    {
        int opcao;
        do 
        {
            System.out.println("Bem-vindo(a) ao Hospital!");
            System.out.println("Escolha uma opção no menu.");
            System.out.println("1 - Gerar código de atendimento");
            System.out.println("2 - Chamar o próximo para ser atendido");
            System.out.println("3 - Exibir todas as pessoas a serem atendidas");
            System.out.println("4 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    gerarCódigo();
                    break;
                case 2:
                    chamaPróximo();
                    break;
                case 3:
                    exibeTodos();
                    break;
                case 4:
                    Sair();
                    break;
                default:
                    System.out.println("É pra escolher uma opção no menu...");
                    break;
            }
            
        } while(opcao != 4);
        
    }

    static void gerarCódigo()
    {
        codigo.offer(num.nextInt(1, 100));
        System.out.println("Código gerado: " + codigo);
    }
    
    static void chamaPróximo()
    {
         System.out.println("Próximo a ser atendido: " + codigo.peek());
         codigo.poll();
    }
    static void exibeTodos()
    {
        System.out.println("Código das pessoas a serem atendidas: ");
        for (Integer item : codigo) {
            
         System.out.println(item + "");
        }
    }
    static void Sair()
    {
         System.out.println("Muito obrigado por utilizar.");
         System.exit(0);
    }
}
