import java.util.Scanner;
public class CadastroDeLogin {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome de usuário(login) : ");
        String login = sc.next();
        if(login.equals("") ||login.equalsIgnoreCase("admin") || login.equalsIgnoreCase("administrador")){
            System.out.print("Usuário inválido");
        }else{
            System.out.print("<" + login + ">" + " cadastrado com sucesso");
        }
    }
}
