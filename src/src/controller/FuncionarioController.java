package controller;
import model.Funcionario;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class FuncionarioController implements Gerenciavel<Funcionario> {
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    // Ariel desenvolveu, e
    // Camille adicionou validações de CPF duplicado (Regrá Negócio), e método de repetição que deixa o codigo mais limpo
    @Override
    public void cadastrar(Funcionario funcionarioNovo) {
        for (Funcionario f: funcionarios){
            if (f.getCpf().equalsIgnoreCase(funcionarioNovo.getCpf())){
                System.out.printf("Erro: Já existe um funcionario com esse CPF, tente novamente");
            }
            return;
        }
        funcionarios.add(funcionarioNovo);
        System.out.println("Funcionário cadastrado com sucesso!");
    }
    // Camille desenvolverá
    @Override
    public void remover(int codigo) {

    }
    // Ariel desenvolveu
    @Override
    public Funcionario consultar(int codigo) {
        for (Funcionario f: funcionarios) {
            if (f.getCodigo() == codigo) {
                return f;
            }
        }
        return null;
    }
    // Ariel desenvolveu,
    // Camille adicionará validação de listas vazias
    @Override
    public void listar() {
        for (int i = 0; i < funcionarios.size(); i++) {
            Funcionario f = funcionarios.get(i);
            System.out.println("------------------");
            System.out.println("Código: " + f.getCodigo());
            System.out.println("Nome: " + f.getNome());
            System.out.println("CPF: " + f.getCpf());
            System.out.println("Telefone: " + f.getMatricula());
            System.out.println("Email: " + f.getCargo());
            System.out.println("------------------");
        }
    }
    public boolean existeFuncionario(int codigo){
        if (consultar(codigo) == null){
            System.out.printf("Funcionário com código " + codigo + ", não encontrado");
        }else{
            consultar(codigo);
            return true;
        }
        return false;
    }

}
