import java.util.*;
import java.lang.*;
import java.io.*;

abstract class remote{
  abstract void power();
}
class TVremote extends remote{
  void power(){
    System.out.println("TV Is On ..");
    }
}

class hi {
  public static void main(String[] args){
    TVremote tv = new TVremote();
    tv.power();
  }
}