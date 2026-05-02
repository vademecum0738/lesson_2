public class Furniture {
    private String color;
    private int weight;
    private String name;
    public Furniture(String color, int weight, String name){
        this.color=color;
        this.weight=weight;
        this.name=name;
    }
    public String getColor(){
        return color;
    }
    public void setColor(String color){
        this.color=color;
    }
    public int getWeight(){
        return weight;
    }
    public void setWeight(int weight){
        this.weight=weight;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name=name;
    }

    @Override
    public String toString() {
        return "color: "+color+"\nweight: "+weight+"\nname: "+name;
    }
}
