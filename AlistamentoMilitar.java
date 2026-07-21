import java.util.Scanner;
public class AlistamentoMilitar {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Digite o seu sexo(M para masculino e F para feminino) :");
        String sexo = input.next();
        System.out.print("Qual a sua idade ? :");
        int idade = input.nextInt();
        if(sexo.equalsIgnoreCase("M") && idade >= 18) {
            System.out.println("Alistamento Obrigatório");
        }else if(sexo.equalsIgnoreCase("M") && idade < 18){
            System.out.println("Alistamento não permitido");
        }else if(sexo.equalsIgnoreCase("F") && idade >= 18){
            System.out.print("Gostaria de se alistar ?(Sim ou Não) :");
            String resposta = input.next();
            if(resposta.equalsIgnoreCase("Sim")){
                System.out.println("Alistamento em processamento");
            }else if(resposta.equalsIgnoreCase("Não")){
                System.out.println("Alistamento Cancelado");
            }
        }else if(sexo.equalsIgnoreCase("F") && idade < 18){
            System.out.println("Alistamento não permitido");
        }else{
            System.out.println("Dados inválidos");
        }
        System.out.println("_________________________");
    }
}
