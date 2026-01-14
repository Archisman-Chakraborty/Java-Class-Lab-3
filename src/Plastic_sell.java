import java.util.Scanner;

class sheet2d{
    double length, breadth;

    void get2d(double l, double b){
        length = l;
        breadth = b;
    }

    double cost2d(){
        double area = length * breadth;
        return area * 40;
    }
}

class box3d extends sheet2d{
    double height;

    void get3d(double l, double b, double h){
        get2d(l, b);
        height = h;
    }

    double cost3d(){
        double volume = length * breadth * height;
        return volume * 60;
    }
}

public class Plastic_sell {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        box3d obj = new box3d();

        System.out.println("Enter Length, Breadth and Height: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();
        double h = sc.nextDouble();

        obj.get3d(l, b, h);

        System.out.println("Cost of 2D Sheet: Rs " + obj.cost2d());
        System.out.println("Cost of 3D Box: Rs " + obj.cost3d());
    }
}
