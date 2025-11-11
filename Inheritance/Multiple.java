package Inheritance;

/**
 * 
 */
 interface Raj  {
public void show();// interface method without data
interface Rani {

public void show1();
// interface method without data

}}
//implentation
class King implements Raj,Rani{
    public void show(){
        System.out.println("come");
    }
    public void show1(){
        System.out.println("come on");

    }
}


    

public class Multiple {
    public static void main(String[] args) {
     King obj=new King();
obj.show();
obj.show1();
    }
}
