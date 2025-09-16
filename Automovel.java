public class Automovel(
    private String placa;
    private String marca;
    private int privFab;
    private double preco;

    public Automovel(placa, marca, privFab, preco){
        this.placa = placa;
        this.marca = marca;
        this.privFab = privFab;
        this.preco = preco;
    }


    //Setters
    public void setPlaca(){
        this.placa = placa;
    }

    public void setMarca(){
        this.marca = marca;
    }

    public void setPrivFab(){
        this.privFab = privFab;
    }

    public void setPreco(){
        this.preco = preco;
    }


    //Getters

    private String getPlaca(){
        return this.placa;
    }

    private String getMarca(){
        return this.marca;
    }

    private int privFab(){
        return this.privFab;
    }

    private double getPreco(){
        return this.preco;
    }
)