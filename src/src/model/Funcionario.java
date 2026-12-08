package model;

public class Funcionario extends Pessoa {
    private String matricula;
    private String cargo;

    public Funcionario(int codigo, String nome, String cpf, String matricula, String cargo) {
        super(codigo, nome, cpf);
        this.matricula = matricula;
        this.cargo = cargo;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public void apresentarDados() {
            System.out.println("------------------");
            System.out.println("Código: " + getCodigo());
            System.out.println("Nome: " + getNome());
            System.out.println("CPF: " + getCpf());
            System.out.println("Matricula: " + getMatricula());
            System.out.println("Cargo: " + getCargo());
            System.out.println("------------------");
        }
}
