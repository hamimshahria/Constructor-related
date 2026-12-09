
package constructor.related;

class PCIU {
    int id;
    String name ;
    public void show() {
    System.out.println("Hi I am a student");
    }
    PCIU(){
    System.out.println("A student ID is created...");
    }
    PCIU(String x){
    System.out.println("A student ID of "+x+" is created.");
    }
}
public class ConstructorRelated{
    public static void main(String [] args){
    PCIU ob1=new PCIU();
    PCIU ob2=new PCIU("Hamim");
    }
}
