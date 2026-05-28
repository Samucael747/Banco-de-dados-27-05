package app.samuel.modularpamiibancodedadossqlite.controller;

import android.content.ContentValues;
import android.content.Context;

import java.util.ArrayList;
import java.util.List;

import app.samuel.modularpamiibancodedadossqlite.datamodel.ClienteDataModel;
import app.samuel.modularpamiibancodedadossqlite.datamodel.ProdutoDataModel;
import app.samuel.modularpamiibancodedadossqlite.datasource.AppDataBase;
import app.samuel.modularpamiibancodedadossqlite.model.Produto;

public class ProdutoController extends AppDataBase implements iCrud<Produto>{

    ContentValues dadosDoObjeto;

    public ProdutoController(Context context) {
        super(context);
    }

    @Override
    public boolean incluir(Produto obj) {
        dadosDoObjeto = new ContentValues();

        dadosDoObjeto.put(ProdutoDataModel.NOME,obj.getNomeProduto());
        dadosDoObjeto.put(ProdutoDataModel.FORNECEDOR,obj.getFornecedor());

        return insert(ProdutoDataModel.TABELA);

    }

    @Override
    public boolean alterar(Produto obj) {

        dadosDoObjeto = new ContentValues();

        dadosDoObjeto.put(ProdutoDataModel.ID,obj.getId());
        dadosDoObjeto.put(ProdutoDataModel.NOME,obj.getNomeProduto());
        dadosDoObjeto.put(ProdutoDataModel.FORNECEDOR,obj.getFornecedor();


        return insert(ClienteDataModel.TABELA,dadosDoObjeto);
    }

    @Override
    public List<Produto> listar() {
        List<Produto> lista = new ArrayList<>();
        return lista;
    }

    @Override
    public boolean deletar(Produto obj) {
        dadosDoObjeto =  new ContentValues();

        dadosDoObjeto.put(ProdutoDataModel.ID,obj.getId());
        return deleteById(ProdutoDataModel.TABELA, id);
    }
}
