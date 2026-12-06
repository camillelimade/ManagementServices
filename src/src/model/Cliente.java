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
    @Override
    public void apresentarDados() {
        System.out.println("Cliente: " + getNome() + " | CPF: " + getCpf() + " | Tel: " + telefone + " | Email: " + email);
    }
}
