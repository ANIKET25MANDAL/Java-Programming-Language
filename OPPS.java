import java.util.*;
public class OPPS {
    public static void main(String[] args) {
                    // Pen p1=new Pen();
                    // p1.set_Color("Blue");
                    // System.out.println(p1.color);
                    // p1.setTip(5);
                    // System.out.println(p1.tip);

            
                    // BankAccount myAccount=new BankAccount();
                    // myAccount.userName="Aniket Kumar Mandal";
                    // myAccount.password="aniiket";
                    // //myAccount.setPassword("aniket");


                    // Pen p1=new Pen();
                    //  p1.set_Color("Blue");
                    //  System.out.println(p1.get_color());
                    //  p1.setTip(5);
                    //  System.out.println(p1.get_tip());


                    //  Student s1=new Student("Aniket");
                    //  Student s2=new Student();
                    //  Student s3=new Student(123);
                    //  System.out.println(s1.student_name);
                    //  System.out.println(s2.student_name);
                    //  System.out.println(s3.student_rollno);

                    // Student s1=new Student();
                    // s1.student_name="Aniket kumar";
                    // s1.student_rollno=1234;
                    // s1.password="abcd";
                    // Student s2=new Student(s1);   
                    // s2.password="xyz";  
                    
                    
                //  Fish wheel=new Fish();
                //  wheel.eat();                           single level inheritance
    

                // Dog dobby=new Dog();
                // dobby.eat();
                // dobby.legs=4;                           Multi-level inheritanace
                // System.out.println(dobby.legs);                     
            
                //    Bird b1=new Bird();
                //    b1.eat();                             Hierarchial inheritanace  
                //    b1.fly();   
                
                
            //   Calculator c1=new Calculator();
            //   System.out.println(c1.sum(1, 02));
            //   System.out.println(c1.sum(1.5f, 2.5f));           Method Overloading
            //   System.out.println(c1.sum(1, 2, 3));    
            
            
                //  Dear d1=new Dear();
                //  d1.eat();                                       Method Overriding

                //  Horse h=new Horse();
                //  h.eat();
                //  h.walk();      
                //  Chicken c=new Chicken();                  Abstraction 
                //  c.eat();
                //  c.walk();
                //  System.out.println(h.color);


            // Queen q=new Queen();
            // q.moves();                                  Interfaces


            //  Student_1 s1=new Student_1();
            //  s1.School_Name="JMV";                     Static Keyword
            //  Student_1 s2=new Student_1();
            //  System.out.println(s2.School_Name);               
            //  Student_1 s3=new Student_1();
            //  s3.School_Name="SSP";
            //  System.out.println(s1.School_Name); 
            
            
             //Horse_2 h=new Horse_2();                  Super Keyword

}   
}


class Pen {
private String color;
private int tip;

int get_tip(){
    return this.tip;
}
String get_color(){
    return this.color;
}
void set_Color(String newColor){
    color=newColor;             //We can also write  this.color=newColor;
}
void setTip(int newTip){
    tip=newTip;
}    
}

 class BankAccount{
    public String userName;
    private  String password;
    public void setPassword(String pwd){
        password=pwd;
    }

 }

class Student{
 String student_name;
 int student_rollno;
 int age;
 String password;
 float student_percentage;
 
 void Calculate_percentage(int phy,int chem, int math){
    student_percentage=(phy+chem+math)/3.0f;

 }
 Student(String s1){    //Constructor       paramateriazed constructor
    this.student_name=s1;                                 //This is also called constuctor overloading
                                                                        
 }
 Student(){      //Non-paramateriazed constructor

 }
 Student(int student_rollno){
    this.student_rollno=student_rollno;
 }
Student(Student s1){     //Copy Constructor
    this.student_name=s1.student_name;
    this.student_rollno=s1.student_rollno;


}

}
//Base Class
class Animal{
        String color;
        void eat(){
        System.out.println("eats anything");
        }
        void breath(){
        System.out.println("breaths");
        }
   
}
//Derived Class
class Fish extends Animal{     //Inheritance                  single level inheritance
    int fins;
    void swims(){
        System.out.println("Swims in water");
    }

}
class Mammal extends Animal{
  int legs;
  void walk(){
    System.out.println("walks");
  }
}
class Dog extends Mammal{
  String breed;                                               //Multi-level inheritance
}
class Bird extends Animal{                                   //Hierarchial inheritance
    void fly(){
        System.out.println("fly");
    }
}

//Method overloading    Compile Time polymorphism
class Calculator{
    int  sum(int a,int b){
          return a+b;
    }
     float sum(float a,float b){
              return a+b;
     }
    int sum(int a,int b,int c){
        return a+b+c;
    }
}

//Method overriding   Run-Time polymorphism
class Dear{
    void eat(){
        System.out.println("eat grass");
    }
}

//Abstracton 
 abstract class Animal_1{
    Animal_1(){
     color="brown";
    }
    String color;
    void eat(){
        System.out.println("Animal eats");
    }  
    abstract void walk();          

}
class Horse extends Animal_1{
    void walk(){
        System.out.println("Horse have 4 legs");
    }
    void change_color(){
      color="dark brwon";
    }
}
 class Chicken extends Animal_1{
    void walk(){
        System.out.println("Chickent have 2 legs");
    }
    void change_color(){
     color="yelloish brown";
    }
}


//Interface
interface ChessPlayer{
   void moves();

}
class Queen implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal(in 4 directon)");
    }
}
class Rook implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right");
    }
}
class King implements ChessPlayer{
    public void moves(){
        System.out.println("up, down, left, right, diagonal(in 1 step)");
    }
}


//Static Keyword
class Student_1{
    String name;
    int rollno;

    static String School_Name;
    void setName(){
        this.name=name;
    }
    String getName(){
        return this.name;
    }


}

//Super Keyword
class Animal_2{
    Animal_2(){
        System.out.println("Animal_2 Constructor is called");
    }
}
class Horse_2 extends Animal_2{
    Horse_2(){
        super();
        System.out.println("Horse_2 constructor is called");
    }
}
    
 