package app.samuel.modularpamiibancodedadossqlite.datamodel;

public class ClienteDataModel {

    //Modelo objeto Relacional

    //Toda Classe Data Model tem essa estrutura
    // 1 - Atributo nome da tabela
    // 2 - Atributo um para com os nomes dos campos
    // 3 - Query para crar a tabela no banco de dados
    // 4 - Queries de consultas gerais
    // 5 - Metodo para gerar o script para criar a tabela


    // 1 - Atributo nome da tabela
    public static final String TABELA = "cliente";

    // 2 - Atributo um para com os nomes dos campos
    public static final String ID = "id";
    public static final String NOME = "nome";
    public static final String EMAIL = "email";

    // 3 - Query para crar a tabela no banco de dados
    public static String queryCriarTabela = "";

    // 4 - Queries de consultas gerais
    public static String criarTabela(){
        queryCriarTabela += "CREATE TABLE " + TABELA + "(";
        queryCriarTabela += ID + " INT AUTOINCREMENT PRIMARY KEY,";
        queryCriarTabela += NOME + " TEXT , ";
        queryCriarTabela += EMAIL + " TEXT ";
        queryCriarTabela += ")";

        return queryCriarTabela; queryCriarTabela: "CREATE TABLE cliente (id integer primary key autoincrement, nome text, email text)";
    }

    // 5 - Metodo para gerar o script para criar a tabela

}
