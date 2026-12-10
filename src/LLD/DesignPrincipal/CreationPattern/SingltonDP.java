package LLD.DesignPrincipal.CreationPattern;
import java.util.*;

// Eger Loading -threadSafe,Compile time , May cause application slow by adding unwanted object creation.
//
//class Instance{
//   private static int count=0;
//   private Instance(){}
//    private  static final Instance Instance=new Instance();
//    public static  Instance getInstance(){
//        count++;
//        return Instance;
//    }
//    public int getCount(){return count;}
//}
//public class SingltonDP {
//    public static void main(String[] args) {
////        Instance Instance=new Instance();  //cannot able to do
//
//        Instance Instance1=Instance.getInstance();
//        Instance Instance2=Instance.getInstance();
//        System.out.println(Instance1.getCount());
//
//
//    }
//}
//-----------------------------------------------------------------------------------------------
// lazy Loading -not an thread safe ,runtime time , fast , may cause inconsistency .

//class Instance{
//    private static int count=0;
//    private Instance(){}
//    private  static  Instance instance;
//    public static  Instance getInstance(){
//        if(instance == null) {
//            instance=new Instance();
//
//        }
//        count++;
//        return instance;
//    }
//    public int getCount(){return count;}
//}
//public class SingltonDP {
//    public static void main(String[] args) {
////        Instance Instance=new Instance();  //cannot able to do
//
//        Instance instance1 = Instance.getInstance();
//        Instance instance2 = Instance.getInstance();
//        System.out.println(instance2==instance1);
//
//
//
//    }
//}

//------------------------------Race Condition resilence ----------------------------------
//class  Instance{
//    private static int count=0;
//    private Instance(){}
//    private  static  Instance instance;
//    public static synchronized Instance getInstance(){      //synchronize way -slow
//        if(instance == null) {
//            instance=new Instance();
//
//        }
//        count++;
//        return instance;
//    }
//    public int getCount(){return count;}
//}
//public class SingltonDP {
//    public static void main(String[] args) {
////        Instance Instance=new Instance();  //cannot able to do
//
//        Instance instance1 = Instance.getInstance();
//        Instance instance2 = Instance.getInstance();
//        System.out.println(instance2==instance1);
//
//
//
//    }
//}


//------------------------------Race Condition resilence ----------------------------------
class  Instance{
    private static int count=0;
    private Instance(){}
    private  static  Instance instance;
    public static  Instance getInstance(){      //Double check way -slight fast
        if(instance == null) {
            synchronized (Instance.class){
                if(instance == null)  instance=new Instance();
            }


        }
        count++;
        return instance;
    }
    public int getCount(){return count;}
}
public class SingltonDP {
    public static void main(String[] args) {
//        Instance Instance=new Instance();  //cannot able to do

        Instance instance1 = Instance.getInstance();
        Instance instance2 = Instance.getInstance();

        System.out.println(instance1.hashCode());
        System.out.println(instance2.hashCode());


    }
}