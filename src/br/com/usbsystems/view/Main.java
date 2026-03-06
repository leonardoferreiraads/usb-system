package br.com.usbsystems.view;

import br.com.usbsystems.model.Endereco;
import br.com.usbsystems.model.Funcionario;
import br.com.usbsystems.model.Gerente;
import br.com.usbsystems.model.Programador;
import br.com.usbsystems.model.Vendedor;

public class Main {

    public static void main(String[] args) {

        // Criando endereço
        Endereco endereco = new Endereco();
        endereco.setNumero(123);
        endereco.setCidade("São Paulo");
        endereco.setEstado("SP");

        // Criando gerente
        Gerente gerente = new Gerente();
        gerente.setNome("Carlos Silva");
        gerente.setCpf("12345678900");
        gerente.setEndereco(endereco);

        // Criando programador
        Programador programador = new Programador();
        programador.setNome("Ana Souza");
        programador.setCpf("98765432100");
        programador.setEndereco(endereco);

        // Criando vendedor
        Vendedor vendedor = new Vendedor();
        vendedor.setNome("João Pereira");
        vendedor.setCpf("11122233344");
        vendedor.setEndereco(endereco);

        // Exibindo informações
        System.out.println("=== GERENTE ===");
        System.out.println("Nome: " + gerente.getNome());


        System.out.println();

        System.out.println("=== PROGRAMADOR ===");
        System.out.println("Nome: " + programador.getNome());


        System.out.println();

        System.out.println("=== VENDEDOR ===");
        System.out.println("Nome: " + vendedor.getNome());

    }

}
