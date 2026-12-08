package model;

public class Cliente extends Pessoa {
    private String telefone;
    private String email;

    public Cliente(int codigo, String nome, String cpf, String telefone, String email) {
        super(codigo, nome, cpf);
        this.telefone = telefone;
        this.email = email;
    }

    public Cliente() {}

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public void apresentarDados(){
            System.out.println("------------------");
            System.out.println("Código: " + getCodigo());
            System.out.println("Nome: " + getNome());
            System.out.println("CPF: " + getCpf());
            System.out.println("Matricula: " + getEmail());
            System.out.println("Cargo: " + getTelefone());
            System.out.println("------------------");
        }
}
