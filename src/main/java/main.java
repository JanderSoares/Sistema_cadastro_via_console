import java.util.ArrayList;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        ArrayList<Usuario> usuarios = new ArrayList<>();
        boolean fim=false;
        int digitou;
        String nome;
        int idade;
        String email;
        Scanner sc=new Scanner(System.in);
        boolean encontrou=false;
        while(!fim){
            System.out.println("\n------ Sistema de Cadastro ------");
            System.out.println("1 - Cadastrar\n2 - Listar\n3 - Buscar\n4 - Finalizar");
            digitou=sc.nextInt();
            if(digitou==1){
                System.out.print("Nome: ");
                sc.nextLine();
                nome=sc.nextLine();
                System.out.print("Idade: ");
                idade=sc.nextInt();
                System.out.print("E-mail: ");
                sc.nextLine();
                email=sc.nextLine();
                usuarios.add(new Usuario(nome, idade, email));
                System.out.println("\nUsuário inserido!");
            }else if(digitou==2){
                if(usuarios.size()==0){
                    System.out.println("Sem usuários registrados!");
                }else{
                    for(Usuario usuario:usuarios){
                        System.out.println(usuario.toString());
                    }
                }
            }else if(digitou==3){
                if(usuarios.size()==0){
                    System.out.println("Sem usuários registrados!");
                }else{
                    System.out.print("Digite o nome: ");
                    sc.nextLine();
                    nome=sc.nextLine();
                    for(Usuario usuario:usuarios){
                        if(usuario.getNome().equals(nome)){
                            System.out.println(usuario.toString());
                            encontrou=true;
                        }
                    }
                    if(encontrou==false){
                        System.out.println("Usuário não encontrado!");
                    }
                    encontrou=false;
                }
            }else{
                System.out.println("\nSistema Finalizado!\n");
                fim=true;
            }
        }
    }
}
