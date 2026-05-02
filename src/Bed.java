public class Bed extends Furniture {
    private boolean prostil;
    private int places;
    private int width;
    public Bed(String color, int weight, String name, boolean prostil, int places, int width){
        super(color,weight,name);
        this.prostil=prostil;
        this.places=places;
        this.width=width;
    }
    public boolean isProstil(){
        return prostil;
    }
    public void setProstil(boolean prostil){
        this.prostil=prostil;
    }
    public int getPlaces(){
        return places;
    }
    public void setPlaces(int places){
        this.places=places;
    }
    public int getWidth(){
        return width;
    }
    public void setWidth(int width){
        this.width=width;
    }

    @Override
    public String toString() {
        return super.toString()+"\nprostil: "+prostil+"\nplaces: "+places+"\nwidth: "+width;
    }
}

