public class Couch extends Furniture {
    private int price;
    private String material;
    public Couch(String color, int weight, String name, int price, String material){
        super(color,weight,name);
        this.price=price;
        this.material=material;
    }
    public int getPrice(){
        return price;
    }
    public void setPrice(int price){
        this.price=price;
    }
    public String getMaterial(){
        return material;
    }
    public void setMaterial(String material){
        this.material=material;
    }

    @Override
    public String toString() {
        return super.toString()+"\nprice: "+price+"\nmaterial: "+material;
    }
}


