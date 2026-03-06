package br.com.usbsystems.model;

public class Programador extends Funcionario{

    private int ramal;

    private boolean bonus;

    public Programador() {
    }

    public Programador(String nome, String cpf, Endereco endereco, double salarioFixo, int ramal, boolean bonus) {
        super(nome, cpf, endereco, salarioFixo);
        this.ramal = ramal;
        this.bonus = bonus;
    }

    public int getRamal() {
        return ramal;
    }

    public void setRamal(int ramal) {
        this.ramal = ramal;
    }

    public boolean isBonus() {
        return bonus;
    }

    public void setBonus(boolean bonus) {
        this.bonus = bonus;
    }

    @Override
    public double getBonus() {
        return this.getBonus() * 0.02;
    }

    @Override
    public String getDetalhamento() {
        return "Nome: " + this.getNome() + "\n Bônus: " + this.isBonus();
    }
}
