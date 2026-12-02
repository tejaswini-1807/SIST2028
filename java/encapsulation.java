import java.util.*;
import java.lang.*;
import java.io.*;

class Speaker {
    private int volume = 10;

    public void setVolume(int v) {
        volume = v;
    }

    public int getVolume() {
        return volume;
    }
}

class Main {
    public static void main(String[] args) {
        Speaker s = new Speaker();
        s.setVolume(25);
        System.out.println("Volume: " + s.getVolume());
    }
}