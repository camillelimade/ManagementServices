package controller;
import java.util.*;
import model.*;
import model.interfaces.Atendivel;
import model.interfaces.Gerenciavel;

public class SolicitacaoController implements Atendivel, Gerenciavel<Solicitacao>{
    private Deque<Solicitacao> fila = new LinkedList<>();
    private final List<Solicitacao> historico = new ArrayList<>();
    private final Deque<Solicitacao> pilhaDesfazer = new ArrayDeque<>();
    private Solicitacao emAtendimento;

    @Override
    public void cadastrar(Solicitacao s) {
        fila.offer(s);
        System.out.println("Solicitação registrada na fila com sucesso");
    }

    @Override
    public void iniciarAtendimento(Funcionario funcionario){
        //checa se emAtendimento é nulo, se nao, causa excecao
        if(emAtendimento!=null){
            throw new IllegalStateException("Ja existe um atendimento em andamento");
        }
        //s e removida da fila
        Solicitacao s = fila.poll();
        //checa se s e nulo, se sim, causa excecao
        if(s==null){
            throw new IllegalStateException("Nao ha solicitacoes na fila");
        }
        //o funcionario passado como parametro e associado a s
        s.setFuncionarioAtendente(funcionario);
        //s muda de status
        s.setStatus(StatusSolicitacao.EM_ANDAMENTO);
        //emAtendimento passa a ser s
        emAtendimento = s;
        //atendimento e incluso na pilha para desfazer processo
        pilhaDesfazer.push(s);
        System.out.println("Atendimento iniciado por: " + funcionario.getNome());
    }

    @Override
    public void finalizarAtendimento(){
        //checa se atendimento e nulo, se sim, causa excecao
        if(emAtendimento==null){
            throw new IllegalStateException("Nenhum atendimento em andamento");
        }
        //muda o status da solicitacao para concluido e chama LocalDateTime.now()
        emAtendimento.concluir();
        //solicitacao e adicionada ao historico
        historico.add(emAtendimento);
        //emAtenimento volta a ser nulo para iniciar outro atendimento futuro
        emAtendimento = null;
        System.out.println("Atendimento finalizado e salvo no histórico com sucesso!");
    }
    public void desfazerUltimaOperacao(){
        //checa se a pilha esta vazia, se sim, causa excecao
        if (pilhaDesfazer.isEmpty()){
            throw new IllegalStateException("Não há operações para desfazer.");
        }
        //remove s da pilha
        Solicitacao s = pilhaDesfazer.pop();
        //valida se a operacao pode ser desfeita
        if (s.getStatus() == StatusSolicitacao.CONCLUIDO){
            pilhaDesfazer.push(s);
            throw new IllegalStateException("Nao é possível desfazer um atendimento já concluído");
        }
        // Desfaz o atendimento, retornando pro inicio da fila
        s.setStatus(StatusSolicitacao.PENDENTE);
        s.setFuncionarioAtendente(null);
        emAtendimento = null;
        fila.addFirst(s);
        System.out.println("Atendimento desfeito. Solicitaçaõ retornou para a fila");
    }
    @Override
    public void remover(int codigo){
        fila.removeIf(s -> s.getId() == codigo);
    }

    @Override
    public Solicitacao consultar(int codigo) {
        for (Solicitacao s : fila) {
            if (s.getId() == codigo) return s;
        }
        for (Solicitacao s : historico) {
            if (s.getId() == codigo) return s;
        }
        return null;
    }

    @Override
    public void listar() { // lista a fila
        if (fila.isEmpty()){
            System.out.println("A fila de atendimento está vazia");
            return;
        }
        System.out.println("---- FILA DE ATENDIMENTO ----");
        for(Solicitacao s : fila){
            //  usando a referencia do objeto Cliente
            System.out.println("ID: " + s.getId());
            System.out.println("Cliente: " + s.getCliente().getNome());
            System.out.println("Tipo: " + s.getTipo());
            System.out.println("Status: " + s.getStatus());
        }
    }

    public String detalharAtendimento(Solicitacao s){
        //verifica se a solicitacao existe
        if (s == null) {
            return "Atendimento não encontrado.";
        }
        //trata funcionario e data, "?" para o caso verdadeiro e ":" para falso
        String nomeFuncionario = (s.getFuncionarioAtendente() != null) ? s.getFuncionarioAtendente().getNome() : "Não atribuído";
        String dataRealizacao = (s.getDataRealizacao() != null) ? s.getDataRealizacao().toString() : "Em aberto";

        return "Numero da Solicitacao: " + s.getId()
                + "\nCliente atendido: " + s.getCliente().getNome()
                + "\nFuncionario responsavel: " + nomeFuncionario
                + "\nDescricao: " + s.getDesc()
                + "\nTipo de atendimento: " + s.getTipo()
                + "\nData da realizacao: " + dataRealizacao
                + "\nStatus: " + s.getStatus();
    }
    public void listarHistorico(){
        if (historico.isEmpty()){
            System.out.println("O historico esta vazio");
            return;
        }
        System.out.println("---- HISTORICO DE ATENDIMENTO ----");
        for (Solicitacao s: historico){
            System.out.println(detalharAtendimento(s));
            System.out.println("------------------------------");
        }
    }
}