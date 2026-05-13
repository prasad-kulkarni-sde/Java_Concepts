package Java_Core;

interface tele_company{
    void tower();
    void range();
}
interface company{
    void name();
    void brand_value();
}
interface services{
    void maintenance();
    void service_cost();
}
class customer implements tele_company, company, services{
    public void tower(){
        System.out.println("Java_Core.company has multiple towers");
    }
    public void range(){
        System.out.println("Company towers have large range");
    }
    public void name(){
        System.out.println("Java_Core.company's name is AT&T");
    }
    public void brand_value(){
        System.out.println("Java_Core.company's brand value is in billions");
    }
    public void maintenance(){
        System.out.println("Java_Core.company's great at maintenance");
    }
    public void service_cost(){
        System.out.println("Java_Core.company's service cost is moderate");
    }
}
public class Java11_Polymorphism_In_Interfaces {
    public static void main(String[]args){
     tele_company new_company= new customer();
     new_company.range();
     new_company.tower();

     company ATT = new customer();
     ATT.brand_value();
     ATT.name();

     services worker = new customer();
     worker.maintenance();
     worker.service_cost();
    }
}

/* 1. Polymorphism in interfaces works just like dynamic method dispatch, as we created reference from one interface
      that object was unable to call method from another interfaces
   2. so, we created reference and object for each single interface
   3. if we desire to use all the method using one single object, we can do it by creating a reference and object of Java_Core.customer class
 */