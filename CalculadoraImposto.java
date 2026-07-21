public class CalculadoraImposto {
    public static void main(String[] args){
        double salario = 2500;
        double resultado = salario * 0.30;
        System.out.println("30% foi : " + resultado);
        resultado = salario * 0.15;
        System.out.println("15% foi : " + resultado);
        resultado = salario * 0.05;
        System.out.println("5% foi  : " + resultado);
    }
}
