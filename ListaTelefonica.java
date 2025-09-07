package org.example;
import java.util.Scanner;
public class Main {
    static String[] nome = new String[5];
    static String[] telefone = new String[5];
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Menu();
       
    }

    static void Menu() {
        int opcao;
       do {
       System.out.println("Escolha uma opção no menu.");
       System.out.println("1 - Cadastrar pessoa");
       System.out.println("2 - Procurar pessoa");
       System.out.println("3 - Exibir todas as pessoas cadastradas");
       System.out.println("4 - Finalizar");

        opcao = scanner.nextInt();
        scanner.nextLine();
        switch (opcao) {
            case 1:
            Cadastrar();
            break;
            case 2:
            Procurar();
            break;
            case 3:
            verTodos();
            break;
            case 4: 
            Sair();
            break;
            default:
            System.out.println("Escolha uma opção no menu.");
            break;
            
        }
    } while (opcao != 4);
 }

    static void Cadastrar() {
        int i = 0;
        System.out.println("Digite 5 nomes e 5 telefones");

        for (i = 0; i < 5; i++)
        {
            System.out.println("Digite o nome:");
            nome[i] = scanner.nextLine();
            System.out.println("Digite o telefone");
            telefone[i] = scanner.nextLine();


        }
    }

    static void Procurar() {
        int i = 0;
        System.out.println("Digite o nome  que deseja encontrar: ");
        String pesquisaNome = scanner.nextLine();
        boolean encontrado = false;
        
        for(i=0; i<5; i++) {
        if (nome[i].equals(pesquisaNome)) {
            System.out.println("Nome: " + nome[i] + " telefone: " + telefone[i]);
            encontrado = true;
            break;
    }      
    }
      if (!encontrado) {
        System.out.println("Não foram encontrados dados correspondentes.");
    }

    }

    static void verTodos() {
        int i = 0;
        boolean cadastrado = false;
        System.out.println("Pessoas cadastradas: ");
        for (i = 0; i < 5; i++) {
            if(nome[i] != null) {
                System.out.println("Nome: " + nome[i] + " telefone: " + telefone[i]);
            cadastrado = true;
            }
    }
        
    if (!cadastrado) {
        System.out.println("Não há pessoas cadastradas. ");
    }
}
    static void Sair() {
        System.out.println("Obrigado por utilizar o programa!!");
        scanner.close();
        System.exit(0);
    }

    
}
 