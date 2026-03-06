package br.com.usbsystems.model;

public class Vendedor extends Funcionario{

    private boolean bonus;

    public Vendedor() {
    }

    public Vendedor(String nome, String cpf, Endereco endereco, double salarioFixo, boolean bonus) {
        super(nome, cpf, endereco, salarioFixo);
        this.bonus = bonus;
    }

    public boolean isBonus() {
        return bonus;
    }

    public void setBonus(boolean bonus) {
        this.bonus = bonus;
    }

    @Override
    public double getBonus() {
        return this.getBonus() * 01.5;
    }

    @Override
    public String getDetalhamento() {
        return "Nome: " + this.getNome() +"\n Bônus: " + this.getBonus();
    }
}
