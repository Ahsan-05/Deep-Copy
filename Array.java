import java.util.Arrays;
public class Array implements Cloneable{
    private int [] anarray={1,2,3,4,5,6,7,8};
    private int value;
    
    // increment function
   
    public void increment(){
         value =0;
         while (value<anarray.length) {
             int a=anarray[value];
             a+=1;
             anarray[value]=a;
             value++;
         }
    }
    @Override
    public String toString() {
        
        return Arrays.toString(anarray);
    }
   
   // Deep copy

    protected Object clone() throws CloneNotSupportedException{
    /* this line create a copy of object and cloned is a refrence variable which is pointing to that 
       object */
       Array cloned =(Array)super.clone();
    /* Now the problem is that in the copied object, the 'anarray' reference still pointing 
       the original array of 1st object. */
    /* This line ensures that 'cloned.anarray' points to a new array in 2nd object
       making it a deep copy */
       cloned.anarray=anarray.clone();    
       return cloned;
    }
}