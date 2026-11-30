package padroescomportamentais.interpreter;

public class Empresa {

    public static String formula = "diaria * diasTrabalhados + salarioBase";

    public static double calcularSalario(double salarioBase, int diasTrabalhados, double diaria) {
        String expressao;
        expressao = formula.replace("salarioBase", Double.toString(salarioBase));
        expressao = expressao.replace("diasTrabalhados", Integer.toString(diasTrabalhados));
        expressao = expressao.replace("diaria", Double.toString(diaria));
        InterpretadorExpressao interpretador = new InterpretadorExpressoesAritmeticas(expressao);
        return interpretador.interpretar();
    }
}

