package app.samuel.modularpamiibancodedadossqlite.model;

public class Produto {

    int idProduto;
    private String nomeProduto;
    private String fornecedor;

    public int getIdProduto(){
        return idProduto;
    }
    public int getId(int id){
        this.id = id;

    }


    public void setIdProduto(int idProduto){
        this.idProduto = idProduto;
    }
    public void setFornecedor(){
        this.fornecedor = fornecedor;
    }

    public String getNomeProduto(){
        return nomeProduto;
    }
    public void getFornecedor(){
        this.fornecedor = fornecedor;
    }

    public void setNomeProduto(String nomeProduto){
        this.nomeProduto = nomeProduto;
    }

}
