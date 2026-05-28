package app.samuel.modularpamiibancodedadossqlite.controller;

import java.util.List;
    //Conector USB 1.0 2.0. 3.0 C
public interface iCrud<T> {

    //Métodos para persistência de dados no bando de Dados

        //Incluir
        //public void incluir(Cliente obj);
        //public void incluir(Produto obj);
    public boolean incluir(T obj);

    public boolean alterar(int id);

    public List<T> listar();

    public boolean deletar(int id);

    //CRUD - Create Rertrieve Update Delete
}
