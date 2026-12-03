package model.interfaces;

public interface Gerenciavel<T> {
    void cadastrar(T objeto);
    void remover(int codigo);
    T consultar(int codigo);
    void listar();
}