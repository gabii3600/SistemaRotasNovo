package br.com.rotas.dao;

import java.util.List;

public interface IRepositorio<T> {
    void salvar(T obj);
    T buscar(int id);
    List<T> listar();
    void remover(int id);
}
