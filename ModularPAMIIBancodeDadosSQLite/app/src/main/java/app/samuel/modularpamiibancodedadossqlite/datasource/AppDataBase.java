package app.samuel.modularpamiibancodedadossqlite.datasource;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import app.samuel.modularpamiibancodedadossqlite.api.AppUtil;
import app.samuel.modularpamiibancodedadossqlite.datamodel.ClienteDataModel;
import app.samuel.modularpamiibancodedadossqlite.datamodel.ProdutoDataModel;
import app.samuel.modularpamiibancodedadossqlite.model.Cliente;

public class AppDataBase extends  SQLiteOpenHelper{
    public static final String DB_NAME = "Loja.sqlite";
    public static final int VERSION = 1;
    private final Object SQLiteDatabase;
    private String ClienteDataModel;

    public AppDataBase(Context context) {
        super(context, DB_NAME, null, VERSION);
        Log.d(AppUtil.TAG, "AppDataBase: Criando conexao");
        SQLiteDatabase db;
        db = getWritableDatabase();

    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(ClienteDataModel.criarTabela());
        Log.d(AppUtil.TAG,"onCreate: Tabela Cliente Criada...." + ClienteDataModel.criarTabela());

        db.execSQL((ProdutoDataModel.criarTabela()));
        Log.d(AppUtil.TAG,"onCreate: Tabela Produto Criada...." + ProdutoDataModel.criarTabela());


    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP DATABASE IF EXISTS " + ClienteDataModel.TABELA);
    }
        public boolean insert(String tabela, ContentValues dados){
            db = getWritableDatabase();
            boolean retorno = false;

            try {
                retorno = db.insertdelete(tabela, "id = ?", new String[]{String.valueOf(id)}) > 0;
            }catch (Exception e) {
                Log.d(AppUtil.TAG, "insert" + e.getMessage());
            }
            return retorno;
        }
    }
