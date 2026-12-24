class Student{
    String name;
    int age;

    public void info(String name){
        System.out.println(name);
    }

    public void info(int age){
        System.out.println(age);
    }
    public void info(String name,int age){
        System.out.println(name+age);
    }
}


public class OOP {
    public static void main(String args[]){
        Student s1= new Student();
        Student s2= new Student();

        s1.name="Sam";
        s1.age=30;

        s2.name="Max";
        s2.age=33;

        s1.info(s1.name);
        s2.info(s2.age);
        






    }

}
