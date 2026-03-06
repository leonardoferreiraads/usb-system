package br.com.usbsystems.model;

public class Gerente extends Funcionario{

    private int sala;

    private int ramal;

    private double faturamentoMensal;

    public Gerente(String nome, String cpf, Endereco endereco, double salarioFixo) {
        super(nome, cpf, endereco, salarioFixo);
    }

    public Gerente(String nome, String cpf, Endereco endereco, double salarioFixo, int sala, int ramal, double faturamentoMensal) {
        super(nome, cpf, endereco, salarioFixo);
        this.sala = sala;
        this.ramal = ramal;
        this.faturamentoMensal = faturamentoMensal;
    }

    public Gerente() {

    }

    @Override
    public double getBonus() {
        return this.getFaturamentoMensal() * 0.05 ;
    }

    @Override
    public String getDetalhamento() {
        return "Nome: " + this.getNome() + "\nFaturamento Mensal: " + this.getFaturamentoMensal();
    }

    public int getSala() {
        return sala;
    }

    public void setSala(int sala) {
        this.sala = sala;
    }

    public int getRamal() {
        return ramal;
    }

    public void setRamal(int ramal) {
        this.ramal = ramal;
    }

    public double getFaturamentoMensal() {
        return faturamentoMensal;
    }

    public void setFaturamentoMensal(double faturamentoMensal) {
        this.faturamentoMensal = faturamentoMensal;
    }
}
