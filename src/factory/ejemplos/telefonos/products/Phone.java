package factory.ejemplos.telefonos.products;

public abstract class Phone {

    private String brand;
    private String model;
    private double price;

    public Phone(){};

    public String getBrand(){
        return this.brand;
    }

    public void setBrand(String brand){
        this.brand = brand;
    }

    public String getModel(){
        return this.model;
    }

    public void setModel(String model){
        this.model = model;
    }

    public String getPrice(){
        return String.format("$%.2f", price);
    }


    public void setPrice(double price){
        this.price = price;
    }

    public String getInformation(){
        return "Marca: " + getBrand() + "| Modelo: " + getModel() + "| Precio: " + getPrice();
    }

    
}