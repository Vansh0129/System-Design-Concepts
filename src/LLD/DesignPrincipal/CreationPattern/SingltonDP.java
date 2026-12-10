package LLD.DesignPrincipal.CreationPattern;
import java.util.*;

class Instacnce{
   private static int count=0;
   private Instacnce(){}
    private  static final Instacnce instacnce=new Instacnce();
    public static  Instacnce getInstance(){
        count++;
        return instacnce;
    }
    public int getCount(){return count;}
}
public class SingltonDP {
    public static void main(String[] args) {
//        Instacnce instacnce=new Instacnce();  //cannot able to do

        Instacnce instacnce1=Instacnce.getInstance();
        Instacnce instacnce2=Instacnce.getInstance();
        System.out.println(instacnce1.getCount());


    }
}
