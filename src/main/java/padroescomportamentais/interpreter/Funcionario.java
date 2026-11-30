package padroescomportamentais.interpreter;

public class Funcionario {
    private double salarioBase;
    private int diasTrabalhados;
    private double diaria;

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }


    public int getDiasTrabalhados() {
        return diasTrabalhados;
    }

    public void setDiasTrabalhados(int diasTrabalhados) {
        this.diasTrabalhados = diasTrabalhados;
    }


    public double getDiaria() {
        return diaria;
    }

    public void setDiaria(double diaria) {
        this.diaria = diaria;
    }


    public double calcularSalario() {
        return Empresa.calcularSalario(this.salarioBase, this.diasTrabalhados, this.diaria);
    }
}
