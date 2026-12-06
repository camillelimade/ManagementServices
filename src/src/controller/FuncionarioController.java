package controller;
import model.Funcionario;
import model.interfaces.Gerenciavel;
import java.util.ArrayList;

public class FuncionarioController implements Gerenciavel<Funcionario> {
    private final ArrayList<Funcionario> funcionarios = new ArrayList<>();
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
    @Override
    public void remover(int codigo) {
        if (funcionarios.isEmpty()){
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
            return;
        }
        for (Funcionario f: funcionarios){
            if (f.getCodigo() == codigo){
                funcionarios.remove(f);
                System.out.printf("Funcionario do codigo " + codigo + ", removido com sucesso!");
            }
        }
        System.out.printf("Funcionario não encontrado, verifique a listagem e tente novamente");
    }
    @Override
    public Funcionario consultar(int codigo) {
        if (funcionarios.isEmpty()){
            System.out.printf("Erro: Não foram encontrados clientes cadastrados no sistema, tente novamente");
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
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.isEmpty()){
                System.out.printf("Erro: Não foram encontrados funcionarios cadastrados no sistema, tente novamente");
                return;
            }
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
