package model;

public class Cliente extends Pessoa {
    String telefone;
    String email;

    public Cliente(String codigo, String nome, String cpf, String telefone, String email) {
        super(codigo, nome, cpf);
        this.telefone = telefone;
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
