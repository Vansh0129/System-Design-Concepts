package LLD.DesignPrincipal.CreationPattern;
import java.util.*;
// Eger Loading -threadSafe,
class Instance{
   private static int count=0;
   private Instance(){}
    private  static final Instance Instance=new Instance();
    public static  Instance getInstance(){
        count++;
        return Instance;
    }
    public int getCount(){return count;}
}
public class SingltonDP {
    public static void main(String[] args) {
//        Instance Instance=new Instance();  //cannot able to do

        Instance Instance1=Instance.getInstance();
        Instance Instance2=Instance.getInstance();
        System.out.println(Instance1.getCount());


    }
}
