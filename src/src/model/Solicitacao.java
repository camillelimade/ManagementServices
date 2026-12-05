package model;

import java.time.LocalDate;
import java.time.LocalDateTime;


public class Solicitacao{
    private int id;
    private static int proximoId = 1;
    private int clienteEmissor;
    private String funcionarioAtendente;
    private String desc;
    private LocalDate dataHora;
    private String tipo;
    private String status = "pendente";
    private LocalDate dataRealizacao;

    public Solicitacao(int id, Pessoa cliente, String desc,LocalDate dataHora, String tipo, String status){
        this.id = proximoId++;
        this.clienteEmissor = cliente.getCodigo();
        this.desc = desc;
        this.dataHora = dataHora;
        this.tipo = tipo;
    }

    public int getId(){
        return id;
    }

    public String getDesc(){
        return desc;
    }

    public String getFuncionarioAtendente() { return funcionarioAtendente; }
    public void setFuncionarioAtendente(String matricula) { this.funcionarioAtendente = matricula; }

    public void setDesc(String desc){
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

    public void concluir() {
        this.status = "concluído";
        this.dataRealizacao = LocalDate.now();
    }

    public LocalDate getDataRealizacao(){
        return dataRealizacao;
    }
}