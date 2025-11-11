package Encapselation;

class A {
    private int age;
    private String name;

    public int getAge() {
        return age;
    }

    public void setAge(int a) {
        this.age = a;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

public class Demo {
    public static void main(String[] args) {
        A obj = new A();
        obj.setAge(11);
        obj.setName("arjun");
        System.out.println(obj.getAge() + " : " + obj.getName());
    }
}
