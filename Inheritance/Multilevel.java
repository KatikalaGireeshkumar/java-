package Inheritance;

public class Multilevel {
    void eat(){System.out.println("eating...");}  

}  
class Don extends Multilevel{  
void bark(){System.out.println("barking...");}  
}  
class BabyDog extends Don{  
void weep(){System.out.println("weeping...");}  
}  
class TestInheritance2{  
public static void main(String args[]){  
BabyDog d=new BabyDog();  
d.weep();  
d.bark();  
d.eat();  
}}  

