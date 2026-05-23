import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Customer{
    String name;
    String address;
    
    public Customer(String name,String address){
        this.name=name;
        this.address=address;
    }
    
    public String getName(){
        return name;
    }
    
    public String getAddress(){
        return address;
    }
    
}


public class Main {
  public static void main(String args[]) {
    List<Customer> ls=List.of(
        new Customer("Vinod","Pune"),
        new Customer("Ganesh","hyd"),
        new Customer("Nitin","Pune")
        );

    List<Customer> ans=ls.stream().filter(temp -> temp.getName().startsWith("V") || temp.getAddress().equals("Pune")
    ).collect(Collectors.toList()); 
      
    for(Customer cr:ans) {
    	System.out.println(cr.getName() + " :" + cr.getAddress());
    }
    
    List<Integer> l1=List.of(1,2,3,4,5);
    List<Integer> l2=List.of(1,2,3,4,5);
    List<Integer> res=Stream.concat(l1.stream(), l2.stream()).collect(Collectors.toList());
    System.out.println(res);
    
  }
}