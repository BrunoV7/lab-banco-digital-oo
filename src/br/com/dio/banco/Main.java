package br.com.dio.banco;

public class Main {
    public static void main(String[] args) {
        Banco meuBanco = new Banco("DIO Bank");

        Cliente bruno = new Cliente();
        bruno.setNome("Bruno Vieira");

        Conta cc = new ContaCorrente(bruno);
        Conta poupanca = new ContaPoupanca(bruno);

        meuBanco.adicionarConta(cc);
        meuBanco.adicionarConta(poupanca);

        cc.depositar(250.0);
        cc.transferir(100.0, poupanca);

        cc.imprimirExtrato();
        poupanca.imprimirExtrato();

        System.out.println();
        meuBanco.exibirClientes();
    }
}
