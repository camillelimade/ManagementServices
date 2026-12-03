package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;


public class Solicitacao implements Atendivel, Gerenciavel{
    private int id;
    private int proximoId = 1;
    private int clienteEmissor;
    private String funcionarioAtendente;
    private String desc;
    private LocalDate dataHora;
    private String tipo;
    private String status = "pendente";

    public Solicitacao(int id, Pessoa cliente, Funcionario funcionario, String desc,LocalDate dataHora, String tipo, String status){
        this.id = proximoId++;
        this.clienteEmissor = cliente.getCodigo();
        this.funcionarioAtendente = funcionario.getMatricula();
        this.desc = desc;
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.status = status;
    }

    public int getId(){
        return id;
    }

    public String getDesc(){
        return desc;
    }

    public void setDesc(){
        this.desc = desc;
    }

    public LocalDate getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDate dataHora) {
        this.dataHora = dataHora;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

   private static Queue<Solicitacao> solicitacoes = new LinkedList<>();
   private static ArrayList<Solicitacao> historico = new Arraylist<>();

    @Override
    public void cadastrar(Solicitacao s){
        solicitacoes.offer(s);
    }

    @Override
    public void remover(){
        solicitacoes.poll();
    }


}