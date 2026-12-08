package controller;
import model.Funcionario;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class FuncionarioController implements Gerenciavel<Funcionario> {
    // ArrayList que aramazena a verdadeira lista de objetos do tipo Funcionarios
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    // Ariel implementou
    public boolean existeCpf (String cpf) {
        for (Funcionario f: funcionarios){
            if (f.getCpf().equalsIgnoreCase(cpf)){
                return true;
            }
        }
        return false;
    }
    // Ariel implementou
    @Override
    public void cadastrar(Funcionario funcionarioNovo) {
        funcionarios.add(funcionarioNovo);
        System.out.println("Funcionário cadastrado com sucesso!");
    }
    // Camille implementou
    @Override
    public void remover(int codigo) {
        boolean removido = funcionarios.removeIf(f -> f.getCodigo() == codigo);
        if (removido) {
            System.out.println("Funcionario do codigo " + codigo + " removido com sucesso!");
        } else {
            System.out.println("Funcionario não encontrado.");
        }
    }
    // Ariel implementou
    @Override
    public Funcionario consultar(int codigo) {
        if (funcionarios.isEmpty()){ // Camille implementou validação de lista vazia
            System.out.printf("Erro: Não foram encontrados funcionários cadastrados no sistema, tente novamente");
            return null;
        }
        for (Funcionario f: funcionarios) { // Ariel implementou e Camille refatorou o for
            if (f.getCodigo() == codigo) {
                return f;
            }
        }
        System.out.println("Não há registro do funcionário registrado no sistema, confira a listagem e tente novamente.");
        return null;
    }
    // Ariel implementou
    @Override
    public void listar() {
            if (funcionarios.isEmpty()){ // Ariel implementou e Camille implementou validação de lista vazia
                System.out.printf("Erro: Não foram encontrados funcionarios cadastrados no sistema, tente novamente");
                return;
            }
            for (Funcionario f: funcionarios) { // Ariel implementou e Camille refatorou o for
                f.apresentarDados();
            }
        }
}
