package model;

public class Funcionario extends Pessoa{
    private String matricula;
    private String cargo;

    public Funcionario(String codigo, String nome, String cpf, String matricula, String cargo) {
        super(codigo, nome, cpf);
        this.matricula = matricula;
        this.cargo = cargo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

}
