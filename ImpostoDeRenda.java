public class ImpostoDeRenda {
    public static void main(String[] args){
        double salario = 4665D;
        if(salario <= 2428.80 ){
            System.out.println("Isento");
        }else if(salario >= 2428.81 && salario <= 3751.05){
            System.out.println("Taxa de 7,5%  R$"+(salario * 0.075));
        }else if(salario >= 3751.06 && salario <= 4664.68){
            System.out.println("Taxa de 22,5%  R$"+(salario * 0.225));
        }else{
            System.out.println("Taxa de 27,5%  R$"+(salario * 0.275));
        }
    }
}
