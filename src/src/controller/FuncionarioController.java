package controller;
import model.Cliente;
import model.Funcionario;
import model.Pessoa;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class FuncionarioController implements Gerenciavel<Funcionario> {
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
    public boolean existeCpf (String cpf) {
        for (Funcionario f: funcionarios){
            if (f.getCpf().equalsIgnoreCase(cpf)){
                return true;
            }
        }
        return false;
    }

    @Override
    public void cadastrar(Funcionario funcionarioNovo) {
        funcionarios.add(funcionarioNovo);
        System.out.println("Funcionário cadastrado com sucesso!");
    }
    @Override
    public void remover(int codigo) {
        boolean removido = funcionarios.removeIf(f -> f.getCodigo() == codigo);
        if (removido) {
            System.out.println("Funcionario do codigo " + codigo + " removido com sucesso!");
        } else {
            System.out.println("Funcionario não encontrado.");
        }
    }
    @Override
    public Funcionario consultar(int codigo) {
        if (funcionarios.isEmpty()){
            System.out.printf("Erro: Não foram encontrados funcionários cadastrados no sistema, tente novamente");
            return null;
        }
        for (Funcionario f: funcionarios) {
            if (f.getCodigo() == codigo) {
                return f;
            }
        }
        System.out.println("Não há registro do funcionário registrado no sistema, confira a listagem e tente novamente.");
        return null;
    }
    @Override
    public void listar() {
            if (funcionarios.isEmpty()){
                System.out.printf("Erro: Não foram encontrados funcionarios cadastrados no sistema, tente novamente");
                return;
            }
            for (Funcionario f: funcionarios) {
                f.apresentarDados();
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
