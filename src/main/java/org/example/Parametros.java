package org.example;

public class Parametros {

    private Parametros() {};
    private static Parametros instance = new Parametros();
    public static Parametros getInstance() {
        return instance;
    }

    private String nomePetshop;
    private String funcionarioLogado;

    public String getNomePetshop() {
        return nomePetshop;
    }

    public void setNomePetshop(String nomePetshop) {
        this.nomePetshop = nomePetshop;
    }

    public String getFuncionarioLogado() {
        return funcionarioLogado;
    }

    public void setFuncionarioLogado(String funcionarioLogado) {
        this.funcionarioLogado = funcionarioLogado;
    }
}

