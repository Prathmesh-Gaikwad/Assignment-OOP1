class Shapes{
    public  void display(){
        System.out.println("Display area");
    }
}
// single level//
class Circle extends Shapes{
    public void area(){
        System.out.println("Area of Circle");
    }

}
// multi level //
class Smallcircle extends Circle{
    public void small(){
        System.out.println("This is a samll circlr");

    }
}

//  Hierarchical //
class  Rectangle extends Shapes{
    public void rectangle(){
        System.out.println("This is a rectangle");
    }
}

// Hierarchical //
class Triangle extends Shapes{
    public void triangle(){
        System.out.println("This is a triangle");
    }
}
public class inheritance1 {
    public static void main(String args[]){
        Shapes s= new Shapes();
        s.display();

       Circle c= new Circle();
       c.area();
       c.display();


        Smallcircle sc= new Smallcircle();
        sc.small();
        sc.area();
        sc.display();

        Rectangle re=new Rectangle();
        re.rectangle();

        Triangle tr= new Triangle();
        tr.triangle();
        tr.display();


    }
}