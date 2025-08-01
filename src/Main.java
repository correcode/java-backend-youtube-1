import model.User;
import service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        Scanner sc = new Scanner(System.in);

        while(true) {
            System.out.println("=========Menu de opcoes=========");
            System.out.println("1_Adicionar usuario");
            System.out.println("2_Listar usuarios");
            System.out.println("3_Atualizar usuarios");
            System.out.println("4_Remover usuarios");
            System.out.println("5_sair");
            System.out.println("Opcao invalida");

            int opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1 -> {
                    System.out.println("Digite o ID para o usuario: ");
                    long id = sc.nextLong();
                    sc.nextLine();
                    System.out.println("Digite o nome: ");
                    String name = sc.nextLine();
                    System.out.println("Digite o email: ");
                    String email = sc.nextLine();
                    System.out.println("Digite a idade do usuario: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    User u = new User(id, name, email, age);
                    userService.addUser(u);
                    System.out.println("Usuario criado!");
                }
                case 2 -> userService.listUser().forEach(System.out::println);

                case 3 -> {
                    System.out.println("ID do usuario para atualizar: ");
                    long id = sc.nextLong();
                    sc.nextLine();
                    System.out.println("Novo nome: ");
                    String name = sc.nextLine();
                    System.out.println("Novo email: ");
                    String email = sc.nextLine();
                    System.out.println("Nova idade: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    User newUser = new User(id, name, email, age);
                    boolean atualizado = userService.updateUser(id, newUser);
                    System.out.println(atualizado ? "Usuario atualizado" : "Usuario nao encontrado");
                }
                case 4 ->  {
                    System.out.println("ID do usuario a remover");
                    long id = sc.nextLong();
                    sc.nextLine();
                    boolean removed = userService.removerUser(id);
                    System.out.println(removed ? "Usuario removido" : "Usuario nao encontrado");
                }
                case 5 -> {
                    System.out.println("Saindo...");
                    return;
                }
                default -> System.out.println("Opcao invalida!");
            }
        }
    }
}