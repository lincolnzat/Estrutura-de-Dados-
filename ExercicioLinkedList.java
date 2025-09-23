import java.util.LinkedList;
import java.util.Scanner;

public class Tarefas
{
    static LinkedList<String> tarefas = new LinkedList<>();
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) 
    {
        Menu();
    }

    static void Menu()
    {
        int opcao;
        do 
        {
            System.out.println("Lista de Tarefas");
            System.out.println("Escolha uma opção no menu.");
            System.out.println("1 - Inserir novo item");
            System.out.println("2 - Listar todos itens");
            System.out.println("3 - Remover primeiro item");
            System.out.println("4 - Inserir tarefa urgente");
            System.out.println("5 - Limpar lista");
            System.out.println("6 - Sair");

            opcao = scanner.nextInt();
            scanner.nextLine();
            switch (opcao) {
                case 1:
                    inserirItem();
                    break;
                case 2:
                    listarItens();
                    break;
                case 3:
                    removePrimeiro();
                    break;
                case 4:
                    inserirUrgente();
                    break;
                case 5:
                    limparLista();
                    break;
                case 6:
                    Sair();
                    break;
                default:
                    System.out.println("É pra escolher uma opção no menu...");
                    break;
            }
            
        } while(opcao != 6);
        
    }

    static void inserirItem()
    {
        String tarefa;
        System.out.println("Digite a tarefa: ");
        tarefa = scanner.nextLine();
        tarefas.add(tarefa);
    }
    
    static void listarItens()
    {
        System.out.println("Todas as tarefas: ");
         for (String item: tarefas) {
             System.out.println(item + "");
         }
    }
    static void removePrimeiro()
    {
        tarefas.removeFirst();
        System.out.println("Primeiro item removido.");
    }
    static void inserirUrgente() {
        System.out.println("Digite a tarefa urgente: ");
        String tarefaUrgente = scanner.nextLine();
        tarefas.addFirst(tarefaUrgente);
        System.out.println("Tarefa urgente adicionada.");
    }
    static void limparLista() {
        tarefas.clear();
        System.out.println("Lista foi limpa.");
    }
    static void Sair()
    {
         System.out.println("Muito obrigado por utilizar.");
         System.exit(0);
    }
}
