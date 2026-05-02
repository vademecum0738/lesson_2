public class Main {
    public static void main(String[] args) {
        Furniture furniture=new Furniture("white",26,"furniture");

        Bed bed=new Bed("white",26,"furniture",true,1,100);

        Couch couch=new Couch("white",26,"furniture",1503,"wood");
        Furniture[]furnitures={furniture,bed,couch};
        for (int i = 0; i < furnitures.length; i++) {
            System.out.println(furnitures[i]+"\n");
        }
    }
}
