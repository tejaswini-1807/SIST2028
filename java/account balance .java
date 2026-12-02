import java.util.*;
import java.lang.*;
import java.io.*;

class Bank_acc{
   private int ac_bal = 1500;
   
   int cardholder(){
     return ac_bal;
    }
}
class hi {
  public static void main(String[] args){
     Bank_acc thiru = new Bank_acc();
     System.out.println(thiru.cardholder());
    }
}