/*Box uses a constructor to initialize the dimensions of a Box */
public class Box {
    double width;
    double height;
    double depth;

    //creating a default constructor
    Box(){
        System.out.println("Constructing Box");
        width=2;
        height=3;
        depth=4;
    }
    //compute and return volume
    double volume(){
        return width * height * depth;
    }
}