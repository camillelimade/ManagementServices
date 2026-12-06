package model;

public abstract class Pessoa  {
    private int codigo;
    private String nome;
    private String cpf;

    public Pessoa(int codigo, String nome, String cpf) {
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
    }

    protected Pessoa(){

    }
    public abstract void apresentarDados();

    public int getCodigo() {
        return codigo;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }


}