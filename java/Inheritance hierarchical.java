import java.util.*;
import java.lang.*;
import java.io.*;

class phone{
  void call(){
    System.out.println("Making a call");
    }
}
class smartphone extends phone{
  void Internet(){
    System.out.println("Browsing Internet...");
    }
}
class message extends phone{
   void text(){
     System.out.println("Sending message..");
     }
 }
class hi {
  public static void main(String[] args){
    smartphone sp = new smartphone();
    message msg = new message();
    sp.call();
    sp.Internet();
    msg.text();
    msg.call();
  }
}