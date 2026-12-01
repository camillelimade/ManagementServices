package model;

public class Funcionario extends Pessoa{
    private String matricula;
    private String cargo;

    public Funcionario(String codigo, String nome, String cpf, String matricula, String cargo) {
        super(codigo, nome, cpf);
        this.matricula = matricula;
        this.cargo = cargo;
    }
}
