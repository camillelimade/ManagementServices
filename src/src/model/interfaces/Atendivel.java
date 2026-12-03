package model.interfaces;

import model.Funcionario;

public interface Atendivel {
    void iniciarAtendimento(Funcionario funcionario);
    void finalizarAtendimento();
}