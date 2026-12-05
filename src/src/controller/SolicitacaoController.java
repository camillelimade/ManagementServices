package controller;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collections;
import java.util.List;
import java.util.Queue;

import model.Funcionario;
import model.Pessoa;
import model.Solicitacao;

public class SolicitacaoController implements Atendivel, Gerenciavel<Solicitacao>{
    private Queue<Solicitacao> fila = new LinkedList<>();
    private final List<Solicitacao> historico =  new ArrayList<>();
    private Solicitacao emAtendimento;

    @Override
    public void iniciarAtendimento(Funcionario funcionario){
        if(emAtendimento!=null){
            throw new IllegalStateException("Ja existe um atendimento em andamento");
        }
        Solicitacao s = fila.poll();
        if(s==null){
            throw new IllegalStateException("Nao ha solicitacoes na fila");
        }
        s.iniciarAtendimento(funcionario);
        emAtendimento = s;
    }

    @Override
    public void finalizarAtendimento(){
        if(emAtendimento==null){
            throw new IllegalStateException("Nenhum atendimento em andamento");
        }
        emAtendimento.concluir();
        historico.add(emAtendimento);
        emAtendimento = null;
    }

    @Override
    public void cadastrar(Pessoa cliente, String desc, String tipo){
        Solicitacao s = new Solicitacao(cliente, desc, LocalDate.now(), tipo);
        fila.offer(s);
        return s;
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
        for(Solicitacao s : fila){
            printf("Numero da Solicitacao: " + s.getId()
                    + "\nCliente atendido: " + s.getClienteEmissor()
                    + "\nDescricao: " + s.getDesc()
                    + "\nData da emissao: " + s.getDataHora
                    + "\nTipo de atendimento: " + s.getTipo()
                    + "\nStatus: " + s.getStatus());
        }
    }

    public Solicitacao consultarHistorico(int numeroSolicitacao){
        for(Solicitacao s : historico){
            if(s.getId() == numeroSolicitacao){
                return s;
            }
        }
        return null;
    }

    public String detalharAtendimento(Solicitacao s){
        return "Numero da Solicitacao: " + s.getId()
                + "\nCliente atendido: " + s.getClienteEmissor()
                + "\nFuncionario responsavel: " + s.getFuncionarioAtendente()
                + "\nDescricao: " + s.getDesc()
                + "\nTipo de atendimento: " + s.getTipo()
                + "\nData da realizacao: " + s.getDataRealizacao()
                + "\nStatus: " + s.getStatus();
    }
}