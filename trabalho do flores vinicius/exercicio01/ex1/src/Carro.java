public class Carro {
    // ATRIBUTOS
    private String cor;
    private String modelo;
    private int ano;

    // CONTRUTOR
    public Carro(String cor, String modelo, int ano){
        this.cor = cor;
        this.modelo = modelo;
        this.ano = ano;

    }

    // metodos 
    public void acelerar (){
        System.out.println(modelo + "\nesta acelerando!");

    }

    public void frear (){
        System.out.println(modelo + "\nesta freando!");

    }
}
