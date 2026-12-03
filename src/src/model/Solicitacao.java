package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Solicitacao{
    private int id;
    private int proximoId = 1;
    private String nomeCliente;
    private String desc;
    private LocalDate dataHora;
    private String tipo;
    private String status = "pendente";

    public Solicitacao(int id, String nomeCliente, String desc,LocalDate dataHora, String tipo, String status){
        this.id = proximoId++;
        this.nomeCliente = nomeCliente;
        this.desc = desc;
        this.dataHora = dataHora;
        this.tipo = tipo;
        this.status = status;
    }

    public int getId(){
        return id;
    }

    public String getNomeCliente(){
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente){
        this.nomeCliente = nomeCliente;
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


}