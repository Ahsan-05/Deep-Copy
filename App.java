public class App {
   
    public void run() throws CloneNotSupportedException{
        Array v1=new Array();
        Array v2=(Array)v1.clone();
       // adding new line
        System.out.println();
       
        System.out.println("v1 =" +v1);
        System.out.println("v2 =" +v2);

        v2.increment();
        System.out.println("v2 = "+v2);

        //see if changeoccur in  v1's element and data items
        System.out.println("v1 :" +v1);
    
    }
}