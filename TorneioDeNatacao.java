import java.util.Scanner;
public class TorneioDeNatacao {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.print("Digite o nome do(a) participante: ");
        String nome = teclado.nextLine();
        System.out.print("Digite a idade do(a) participante: ");
        int idade = teclado.nextInt();
        if(idade <= 10){
            System.out.println(nome + " participará da categoria INFANTIL");
        }else if(idade >= 11 && idade <= 15){
            System.out.println(nome + " participará da categoria JUVENIL");
        }else if(idade >= 16 && idade <= 19){
            System.out.println(nome + " participará da categoria PRÉ-ADULTO");
        }else{
            System.out.println(nome + " participará da categoria ADULTO");
        }
        System.out.println("Obrigada pela inscrição <3 ");
    }
}
