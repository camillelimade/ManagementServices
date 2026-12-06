package model;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Solicitacao{
    private int id;
    private static int proximoId = 1;
    // relacionamento entre objetos, recebe a instancia do Cliente e Funcionario

    private Cliente cliente;
    private Funcionario funcionarioAtendente;

    private String desc;
    private LocalDateTime dataHora;
    private String tipo;
    private StatusSolicitacao status;
    private LocalDateTime dataRealizacao;

    public Solicitacao(Cliente cliente, String desc, String tipo){
        this.id = proximoId++;
        this.cliente = cliente;
        this.desc = desc;
        this.dataHora = LocalDateTime.now();
        this.tipo = tipo;
        this.status = StatusSolicitacao.PENDENTE;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static int getProximoId() {
        return proximoId;
    }

    public static void setProximoId(int proximoId) {
        Solicitacao.proximoId = proximoId;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Funcionario getFuncionarioAtendente() {
        return funcionarioAtendente;
    }

    public void setFuncionarioAtendente(Funcionario funcionarioAtendente) {
        this.funcionarioAtendente = funcionarioAtendente;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public StatusSolicitacao getStatus() {
        return status;
    }

    public void setStatus(StatusSolicitacao status) {
        this.status = status;
    }

    public LocalDateTime getDataRealizacao() {
        return dataRealizacao;
    }

    public void setDataRealizacao(LocalDateTime dataRealizacao) {
        this.dataRealizacao = dataRealizacao;
    }

    public void concluir() {
        this.status = StatusSolicitacao.CONCLUIDO;
        this.dataRealizacao = LocalDateTime.now();
    }
}