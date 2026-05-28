package app.samuel.modularpamiibancodedadossqlite.controller;


import android.content.ContentValues;
import android.content.Context;
import android.util.Log;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import app.samuel.modularpamiibancodedadossqlite.api.AppUtil;
import app.samuel.modularpamiibancodedadossqlite.datamodel.ClienteDataModel;
import app.samuel.modularpamiibancodedadossqlite.datasource.AppDataBase;
import app.samuel.modularpamiibancodedadossqlite.model.Cliente;

public class ClienteController extends AppDataBase implements  iCrud<Cliente> {
    ContentValues dadoDoObjeto;
    public ClienteController(Context context) {
        super(context);
        Log.d(AppUtil.TAG, "ClienteController: Conectado");
    }

    @Override
    public static boolean incluir(Cliente obj) {
        dadoDoObjeto = new ContentValues();
        dadoDoObjeto.put(ClienteDataModel.ID, obj.getNome());
        dadoDoObjeto.put(ClienteDataModel.NOME, obj.getNome());
        dadoDoObjeto.put(ClienteDataModel.EMAIL, obj.getEmail());

        return insert(ClienteDataModel.TABELA, dadoDoObjeto);
    }

    @Override
    public boolean alterar(Cliente obj){

        dadoDoObjeto = new ContentValues();
        dadoDoObjeto.put(ClienteDataModel.ID, obj.getId());
        dadoDoObjeto.put(ClienteDataModel.NOME, obj.getId());
        dadoDoObjeto.put(ClienteDataModel.EMAIL, obj.getId());
        return false;
    }

    @Override
    public List<Cliente> listar() {
        List<Cliente> lista = new ArrayList<>();
        return lista;
    }

    public boolean deletar(Cliente obj){
        dadoDoObjeto = new ContentValues();

        dadoDoObjeto.put((ClienteDataModel.ID,obj.getId());
        return insert(ClienteDataModel.TABELA, dadoDoObjeto);
    }

    public boolean verificarPagamentoEmDia(){


        return true;
    }


}
