public class Cylinder {
    private double radius;
    private double height;
    public Cylinder(double radius, double height){
        this.radius=radius;
        this.height=height;
    }
    public double sArea(){
        return 2*3.14*radius*(radius+height);
    }
    public double volume(){
        return 3.14*height*radius*radius;
    }
    public String toString() {
        return "Cylinder with radius:" +  radius + " and height: "+ height;
    }
}

