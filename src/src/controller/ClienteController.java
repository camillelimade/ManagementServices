package controller;
import model.Cliente;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class ClienteController implements Gerenciavel<Cliente> {
    private final ArrayList<Cliente> clientes = new ArrayList<>();
    // Método que verifica a existência do cpf inserido pelo usuário
    public boolean existeCpf (String cpf){
        for (Cliente c: clientes){ //Percorre o vetor clientes
            if (c.getCpf().equalsIgnoreCase(cpf)){
                return true; //Retorna true caso o cpf seja encontrado
            }
        }
        return false; // retorna false caso o if dentro do for seja ignorado
    }
    // Ariel desenvolveu
    @Override
    public void cadastrar(Cliente clienteNovo) {
        clientes.add(clienteNovo);
        System.out.println("Cliente cadastrado com sucesso!");
    }
    // Camille implementou
    @Override
    public void remover(int codigo) {
        boolean removido = clientes.removeIf(c -> c.getCodigo() == codigo);
        if (removido) {
            System.out.println("Cliente do código " + codigo + " removido com sucesso!");
        } else {
            System.out.println("Cliente não encontrado."); // tratamento de condicional
        }
    }
    // Ariel implementou
    @Override
    public Cliente consultar(int codigo) {
        if (clientes.isEmpty()){ // Camille implementou validação de lista vazia
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
            return null;
        }
        for (Cliente c: clientes){ // Ariel criou e Camille refatorou
            if(c.getCodigo() == (codigo)){
                return c;
            }
        }
        System.out.println("Não há registro do cliente registrado no sistema, confira a listagem e tente novamente.");
        return null;
    }
    // Ariel implementou
    @Override
    public void listar() {
        if (clientes.isEmpty()){ // Camille implementou validação de lista vazia
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
            return;
        }
        for (Cliente c: clientes) { // Ariel criou e Camille refatorou
            c.apresentarDados();
        }
    }
}
